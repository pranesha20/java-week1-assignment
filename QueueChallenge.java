import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class QueueChallenge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<String> customers = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== CUSTOMER SERVICE QUEUE =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Customer");
            System.out.println("3. View Next Customer");
            System.out.println("4. Display Queue");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer Name: ");
                    String customer = sc.nextLine();

                    customers.add(customer);
                    System.out.println("Customer added to queue!");
                    break;

                case 2:
                    if (!customers.isEmpty()) {
                        String servedCustomer = customers.poll();

                        System.out.println("Serving Customer: "
                                + servedCustomer);
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 3:
                    if (!customers.isEmpty()) {
                        System.out.println("Next Customer: "
                                + customers.peek());
                    } else {
                        System.out.println("No customers waiting!");
                    }
                    break;

                case 4:
                    System.out.println("\nCurrent Customer Queue:");

                    if (customers.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        for (String name : customers) {
                            System.out.println(name);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Customer Service System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}