public class Student {
    private final String name;
    private int bagSize;
    private boolean bagStored;

    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("a student must have a name");
        }
        this.name = name.trim();
        setBagSize(bagSize);
    }

    public void setBagSize(int size) {
        if (!Locker.isValidSize(size)) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        if (bagStored) {
            throw new IllegalStateException(name + " cannot change a bag that is in a locker");
        }
        bagSize = size;
    }

    void setBagStored(boolean stored) {
        bagStored = stored;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public boolean isBagStored() {
        return bagStored;
    }
}
