import java.util.Scanner;

public class ContactManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add/Update Contact");
            System.out.println("2. Search Contacts");
            System.out.println("3. Delete Contact");
            System.out.println("4. Show All Contacts");
            System.out.println("5. Exit");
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
                    System.out.println("\nSearch by:");
                    System.out.println("1. First Name");
                    System.out.println("2. Last Name");
                    System.out.println("3. Phone Number");
                    System.out.print("Enter choice: ");
                    int searchChoice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter search term: ");
                    String searchTerm = sc.nextLine();

                    switch (searchChoice) {
                        case 1:
                            manager.searchContacts("first", searchTerm);
                            break;
                        case 2:
                            manager.searchContacts("last", searchTerm);
                            break;
                        case 3:
                            manager.searchContacts("phone", searchTerm);
                            break;
                        default:
                            System.out.println("Invalid search choice.");
                    }
                    break;

                case 3:
                    System.out.print("Enter phone number to delete (+countrycodeXXXXXXXXXX): ");
                    String deletePhone = sc.nextLine();
                    manager.deleteContact(deletePhone);
                    break;

                case 4:
                    manager.showAllContacts();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
        }
    }
}
