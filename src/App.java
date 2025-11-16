import java.util.Scanner;

public class App {
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        clearConsole();
        while (true) {
            System.out.print("Enter your level: ");
            String userInput = input.nextLine().trim();
            try {
                int level = Integer.parseInt(userInput);
                System.out.println("Your level is: " + level + "!");
            } catch (Exception e) {
                System.out.println("Invalid input. Unfortunately, '" + userInput
                        + "' is not a valid level. (Please enter a number)");
            }
        }

    }

    private static void clearConsole() {
        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
    }
}
