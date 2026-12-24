/** Task 5: run this class to check the program. Every test starts with new lockers. */
public class LockerTests {
    private static final String SIZES = "10 20 20 30 50 80";

    private int number;
    private int passed;

    public static void main(String[] args) {
        LockerTests tests = new LockerTests();
        tests.runAll();
    }

    private void runAll() {
        System.out.println("--- Normal cases ---");
        check(SIZES, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        check(SIZES, "put Aliya 15; take Aliya", "Aliya took the bag from locker 2");
        check(SIZES, "put Dias 25; where Dias", "Dias: locker 4");
        check(SIZES, "put Aliya 15; take Aliya; put Dias 20", "Dias -> locker 2 (20 l)");

        System.out.println("--- Edge cases ---");
        check(SIZES, "put Aliya 20", "Aliya -> locker 2 (20 l)");
        check(SIZES, "put Aliya 21", "Aliya -> locker 4 (30 l)");
        check(SIZES, "put Aliya 20; put Erlan 20", "Erlan -> locker 3 (20 l)");
        check("30 10 20", "put Aliya 5", "Aliya -> locker 2 (10 l)");
        check(SIZES, "put Aliya 1", "Aliya -> locker 1 (10 l)");
        check("100", "put Aliya 100", "Aliya -> locker 1 (100 l)");
        check(SIZES, "put Timur 81", "Error: no free locker for Timur");

        System.out.println("--- Wrong input ---");
        check(SIZES, "put Erlan 120", "Error: a bag must have 1-100 l");
        check(SIZES, "put Erlan 0", "Error: a bag must have 1-100 l");
        check(SIZES, "put Erlan abc", "Error: \"abc\" is not a correct whole number");
        check(SIZES, "put Aliya 15; put Aliya 5", "Error: Aliya already has a locker");
        check(SIZES, "take Bob", "Error: Bob has no locker");
        check(SIZES, "put Aliya", "Error: write the command as: put <name> <size>");
        check(SIZES, "jump", "Error: unknown command, type help");

        System.out.println("Passed: " + passed + " of " + number);
    }

    /** Runs the commands (divided by ";") and compares the last answer with the expected one. */
    private void check(String sizes, String commands, String expected) {
        CommandProcessor processor = new CommandProcessor();
        processor.createLockers(String.valueOf(sizes.split(" ").length), sizes);
        String actual = "";
        for (String command : commands.split(";")) {
            actual = processor.execute(command);
        }

        number++;
        String result = "FAIL";
        if (actual.equals(expected)) {
            result = "PASS";
            passed++;
        }
        System.out.println(number + ". [" + sizes + "] " + commands);
        System.out.println("   expected: " + expected);
        System.out.println("   actual:   " + actual);
        System.out.println("   " + result);
    }
}
