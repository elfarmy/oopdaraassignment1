import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CommandProcessor processor = new CommandProcessor();

        while (!processor.isReady()) {
            System.out.println("Enter the number of lockers, then their sizes on the next line:");
            String count = readLine(scanner);
            String sizes = readLine(scanner);
            if (count == null || sizes == null) {
                return;
            }
            System.out.println(processor.createLockers(count, sizes));
        }

        System.out.println(processor.execute("help"));
        String line = readLine(scanner);
        while (line != null && !line.trim().equals("exit")) {
            System.out.println(processor.execute(line));
            line = readLine(scanner);
        }
    }

    private static String readLine(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }
}
