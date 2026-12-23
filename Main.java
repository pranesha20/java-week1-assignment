import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BankAccount account = new BankAccount(10000.00);

        BankingApp app = new BankingApp(account, scanner);

        app.start();

        scanner.close();
    }
}