/** Turns text commands into calls of LockerRoom methods and returns the text to print. */
public class CommandProcessor {
    private static final String HELP = "Commands: put <name> <size>, take <name>, where <name>, "
            + "status, report, day <barcode>, help, exit";

    private LockerRoom room; // null until the lockers are created

    public boolean isReady() {
        return room != null;
    }

    /** Creates the lockers, for example from "3" and "10 20 30" (Task 1). */
    public String createLockers(String countText, String sizesText) {
        try {
            int capacity = parseNumber(countText.trim());
            LockerRoom newRoom = new LockerRoom(capacity);
            String[] sizes = splitWords(sizesText);
            if (sizes.length != capacity) {
                throw new IllegalArgumentException("enter exactly " + capacity + " locker sizes");
            }
            for (String size : sizes) {
                newRoom.addLocker(parseNumber(size));
            }
            room = newRoom; // only if all the sizes are correct
            return room.getStatus();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    /** Runs one command. A wrong command gives a text that starts with "Error:". */
    public String execute(String line) {
        try {
            return run(splitWords(line));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    private String run(String[] words) {
        if (!isReady()) {
            throw new IllegalStateException("create the lockers first");
        }
        switch (words[0]) {
            case "put":
                checkLength(words, 3, "put <name> <size>");
                Student student = new Student(words[1], parseNumber(words[2]));
                Locker given = room.put(student);
                return student.getName() + " -> locker " + given.getNumber()
                        + " (" + given.getSize() + " l)";
            case "take":
                checkLength(words, 2, "take <name>");
                return words[1] + " took the bag from locker " + room.take(words[1]).getNumber();
            case "where":
                checkLength(words, 2, "where <name>");
                return words[1] + ": locker " + room.getLockerOf(words[1]).getNumber();
            case "status":
                checkLength(words, 1, "status");
                return room.getStatus();
            case "report":
                checkLength(words, 1, "report");
                return room.getReport();
            case "day":
                checkLength(words, 2, "day <barcode>");
                return runDay(words[1]);
            case "help":
                return HELP;
            default:
                throw new IllegalArgumentException("unknown command, type help");
        }
    }

    /** Task 4: each digit d of the barcode gives a bag of (d + 1) * 5 liters. */
    private String runDay(String barcode) {
        if (!barcode.matches("[0-9]{6}")) {
            throw new IllegalArgumentException("a barcode must have 6 digits");
        }
        // A separate processor with empty lockers, so the current lockers do not change
        CommandProcessor day = new CommandProcessor();
        day.createLockers("6", "10 20 20 30 50 80");

        String text = "";
        for (int i = 0; i < barcode.length(); i++) {
            int digit = barcode.charAt(i) - '0';
            text += day.runAndShow("put S" + (i + 1) + " " + (digit + 1) * 5);
        }
        text += day.runAndShow("take S2");
        text += day.runAndShow("take S5");
        text += day.runAndShow("put S7 40");
        text += day.runAndShow("put S8 15");
        return text + day.execute("report");
    }

    private String runAndShow(String command) {
        return command + ": " + execute(command) + "\n";
    }

    private static String[] splitWords(String line) {
        return line.trim().split("\\s+");
    }

    private static void checkLength(String[] words, int length, String format) {
        if (words.length != length) {
            throw new IllegalArgumentException("write the command as: " + format);
        }
    }

    private static int parseNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + text + "\" is not a correct whole number");
        }
    }
}
