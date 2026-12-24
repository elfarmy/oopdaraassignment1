/** All lockers of the gym. */
public class LockerRoom {
    private static final int MAX_CAPACITY = 1000;

    private final Locker[] lockers;
    private int count; // how many lockers are already added

    public LockerRoom(int capacity) {
        if (capacity < 1 || capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("the number of lockers must be 1-" + MAX_CAPACITY);
        }
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    /** Gives the student the best locker and returns this locker. */
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("there is no student");
        }
        if (findByOwner(student.getName()) != null) { // rule 3
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = findBestLocker(student);
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    /** Makes the student's locker free and returns this locker. */
    public Locker take(String name) {
        Locker locker = getLockerOf(name);
        locker.take();
        return locker;
    }

    public Locker getLockerOf(String name) {
        Locker locker = findByOwner(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    // Rule 2: the smallest free locker that fits the bag.
    // "<" and not "<=": if the sizes are equal, the first one (smaller number) stays.
    private Locker findBestLocker(Student student) {
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.fits(student)
                    && (best == null || locker.getSize() < best.getSize())) {
                best = locker;
            }
        }
        return best;
    }

    private Locker findByOwner(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text += "\n";
            }
            text += lockers[i];
        }
        return text;
    }

    public String getReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int emptySpace = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker;
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                text += ", empty " + locker.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += locker.getSize();
                emptySpace += locker.getEmptySpace();
            }
            text += "\n";
        }
        int bags = occupiedVolume - emptySpace;
        return text
                + "Occupied lockers: " + occupied + " of " + count + "\n"
                + "Free volume: " + freeVolume + " l\n"
                + "Occupied volume: " + occupiedVolume + " l (bags " + bags
                + " l, empty " + emptySpace + " l)";
    }
}
