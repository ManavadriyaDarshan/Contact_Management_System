import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Contact class to store contact details
class Contact {
    private String firstName;
    private String lastName;
    private String phoneNumber; // E164 format (+91XXXXXXXXXX)

    public Contact(String firstName, String lastName, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getPhoneNumber() { return phoneNumber; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + phoneNumber + ")";
    }
}

// Manager class to handle contact operations
class ContactManager {
    private Map<String, Contact> contacts = new HashMap<>();

    // Add or update a contact
    public void addOrUpdateContact(String firstName, String lastName, String phoneNumber) {
        if (!phoneNumber.matches("^\\+\\d{10,15}$")) {
            System.out.println(" Invalid phone number format. Must be in E164 format (e.g., +919876543210)");
            return;
        }

        if (contacts.containsKey(phoneNumber)) {
            // Update contact
            Contact existing = contacts.get(phoneNumber);
            existing.setFirstName(firstName);
            existing.setLastName(lastName);
            System.out.println(" Contact updated successfully.");
        } else {
            // Add new contact
            Contact newContact = new Contact(firstName, lastName, phoneNumber);
            contacts.put(phoneNumber, newContact);
            System.out.println(" New contact added successfully.");
        }
    }

    // Display all contacts
    public void showAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        System.out.println("\n Contact List:");
        for (Contact contact : contacts.values()) {
            System.out.println(contact);
        }
    }
}

public class ContactManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add/Update Contact");
            System.out.println("2. Show All Contacts");
            System.out.println("3. Exit");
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
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
