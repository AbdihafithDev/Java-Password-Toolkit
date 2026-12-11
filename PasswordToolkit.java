
import java.util.Scanner;

public class PasswordToolkit {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PasswordGenerator generator = new PasswordGenerator();
        PasswordChecker checker = new PasswordChecker();

        boolean running = true;

        System.out.println("====================================");
        System.out.println("       JAVA PASSWORD TOOLKIT");
        System.out.println("====================================");

        while (running) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Generate a password");
            System.out.println("2. Check password strength");
            System.out.println("3. Exit");

            System.out.print("\nChoose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.print("Enter password length (8-64): ");

                    try {
                        int length = Integer.parseInt(scanner.nextLine());

                        String password = generator.generatePassword(length);

                        System.out.println("\nGenerated Password:");
                        System.out.println(password);
                        System.out.println("\nPassword generated successfully!");

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case "2":
                    System.out.print("Enter a test password: ");

                    String password = scanner.nextLine();

                    if (password.isEmpty()) {
                        System.out.println("Password cannot be empty.");
                    } else {
                        checker.checkPassword(password);
                    }

                    break;

                case "3":
                    System.out.println("\nThank you for using");
                    System.out.println("JAVA PASSWORD TOOLKIT!");

                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid option.");
                    System.out.println("Please choose 1, 2 or 3.");
            }
        }

        scanner.close();
    }
}

