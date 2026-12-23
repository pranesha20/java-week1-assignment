import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListChallenge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== BOOK MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Update Book");
            System.out.println("4. Search Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book name: ");
                    String newBook = sc.nextLine();

                    books.add(newBook);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter book name to remove: ");
                    String removeBook = sc.nextLine();

                    if (books.remove(removeBook)) {
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter old book name: ");
                    String oldBook = sc.nextLine();

                    int index = books.indexOf(oldBook);

                    if (index != -1) {
                        System.out.print("Enter new book name: ");
                        String updatedBook = sc.nextLine();

                        books.set(index, updatedBook);
                        System.out.println("Book updated successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter book name to search: ");
                    String searchBook = sc.nextLine();

                    if (books.contains(searchBook)) {
                        System.out.println("Book found!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.println("\nAvailable Books:");

                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (String book : books) {
                            System.out.println(book);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Book Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}