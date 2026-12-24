public class Locker {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private final int number;
    private final int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (!isValidSize(size)) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public static boolean isValidSize(int size) {
        return size >= MIN_SIZE && size <= MAX_SIZE;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean fits(Student student) {
        return student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("there is no student");
        }
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is occupied");
        }
        if (student.isBagStored()) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        if (!fits(student)) {
            throw new IllegalStateException("the bag does not fit locker " + number);
        }
        owner = student;
        student.setBagStored(true);
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is empty");
        }
        Student student = owner;
        owner = null;
        student.setBagStored(false);
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
