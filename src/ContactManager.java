import java.util.HashMap;
import java.util.Map;

public class ContactManager {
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

    // Delete a contact
    public void deleteContact(String phoneNumber) {
        if (contacts.containsKey(phoneNumber)) {
            contacts.remove(phoneNumber);
            System.out.println("Contact deleted successfully.");
        } else {
            System.out.println("No contact found with phone number: " + phoneNumber);
        }
    }

    // Search contacts
    public void searchContacts(String searchType, String searchTerm) {
        searchTerm = searchTerm.toLowerCase();
        int count = 0;

        System.out.println("\nSearch Results:");
        for (Contact contact : contacts.values()) {
            String firstName = contact.getFirstName().toLowerCase();
            String lastName = contact.getLastName().toLowerCase();
            String phoneNumber = contact.getPhoneNumber();

            boolean match = false;

            switch (searchType.toLowerCase()) {
                case "first":
                    match = firstName.startsWith(searchTerm);
                    break;
                case "last":
                    match = lastName.startsWith(searchTerm);
                    break;
                case "phone":
                    match = phoneNumber.contains(searchTerm);
                    break;
                default:
                    System.out.println("Invalid search type.");
                    return;
            }

            if (match) {
                System.out.println(contact);
                count++;
            }
        }

        System.out.println("Total contacts found: " + count);
        if (count == 0) System.out.println("No matching contacts found.");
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
