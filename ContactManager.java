package ContactManagementSystem;
import java.util.*;

public class ContactManager {

    private HashMap<String, Contact> contacts = new HashMap<>();

    public void addContact(String name, String phone) {

        if (contacts.containsKey(name)) {
            System.out.println("Contact already exists!");
            return;
        }

        contacts.put(name, new Contact(name, phone));
        System.out.println("Contact Added Successfully!");
    }

    public void searchContact(String name) {
        Contact contact = contacts.get(name);

        if (contact != null) {
            System.out.println(contact);
        } else {
            System.out.println("Contact Not Found!");
        }
    }
    public void updateContact(String name, String newPhone) {
        if (contacts.containsKey(name)) {
            contacts.put(name, new Contact(name, newPhone));
            System.out.println("Contact Updated!");
        } else {
            System.out.println("Contact Not Found!");
        }
    }
    public void deleteContact(String name) {
        if (contacts.remove(name) != null) {
            System.out.println("Contact Deleted!");
        } else {
            System.out.println("Contact Not Found!");
        }
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No Contacts Available.");
            return;
        }
        System.out.println("Total Contacts: " + contacts.size());

        for (Contact contact : contacts.values()) {
            System.out.println(contact);
        }
    }
}