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
