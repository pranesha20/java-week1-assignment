import java.util.Scanner;

public class BankingApp {
    private BankAccount account;
    private Scanner scanner;

    public BankingApp(BankAccount account, Scanner scanner) {
        this.account = account;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter deposit amount: ");
                        double depositAmount =
                            Double.parseDouble(scanner.nextLine().trim());

                        account.deposit(depositAmount);
                        break;

                    case "2":
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount =
                            Double.parseDouble(scanner.nextLine().trim());

                        account.withdraw(withdrawAmount);
                        break;

                    case "3":
                        System.out.printf(
                            "Current Balance: Rs. %.2f%n",
                            account.getBalance()
                        );
                        break;

                    case "4":
                        System.out.println(
                            "Thank you for using the Banking Application!"
                        );
                        running = false;
                        break;

                    default:
                        System.out.println(
                            "Invalid choice. Please enter 1, 2, 3, or 4."
                        );
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}