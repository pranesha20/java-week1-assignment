import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapChallenge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Retrieve Student");
            System.out.println("3. Update Student");
            System.out.println("4. Check Student ID");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (students.containsKey(id)) {
                        System.out.println("Student ID already exists!");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        students.put(id, name);
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    if (students.containsKey(searchId)) {
                        System.out.println("Student Name: "
                                + students.get(searchId));
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    if (students.containsKey(updateId)) {
                        System.out.print("Enter New Student Name: ");
                        String newName = sc.nextLine();

                        students.put(updateId, newName);
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int checkId = sc.nextInt();

                    if (students.containsKey(checkId)) {
                        System.out.println("Student ID exists!");
                    } else {
                        System.out.println("Student ID does not exist!");
                    }
                    break;

                case 5:
                    System.out.println("\nStudent Records:");

                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        for (Map.Entry<Integer, String> entry
                                : students.entrySet()) {

                            System.out.println("ID: " + entry.getKey()
                                    + " | Name: " + entry.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}