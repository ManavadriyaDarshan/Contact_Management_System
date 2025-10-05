import java.util.Scanner;

public class ContactManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add/Update Contact");
            System.out.println("2. Show All Contacts");
            System.out.println("3. Delete Contact");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter first name: ");
                    String firstName = sc.nextLine();
                    System.out.print("Enter last name: ");
                    String lastName = sc.nextLine();
                    System.out.print("Enter phone number (+countrycodeXXXXXXXXXX): ");
                    String phoneNumber = sc.nextLine();
                    manager.addOrUpdateContact(firstName, lastName, phoneNumber);
                    break;

                case 2:
                    manager.showAllContacts();
                    break;

                case 3:
                    System.out.print("Enter phone number to delete (+countrycodeXXXXXXXXXX): ");
                    String deletePhone = sc.nextLine();
                    manager.deleteContact(deletePhone);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
