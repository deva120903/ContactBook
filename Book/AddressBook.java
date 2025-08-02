package Book;

import java.util.*;
import java.util.regex.Pattern;

public class AddressBook {
    protected List<Contacts> contacts;
    protected FileHandler csvHandler;

    private static final String NAME_REGEX = "^[A-Za-z ]+$";
    private static final String PHONE_REGEX = "^\\d{10}$";
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    public AddressBook(String filename) {
        csvHandler = new FileHandler(filename);
        contacts = csvHandler.loadContacts();
    }

    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        System.out.println("Contact List");
        int i = 1;
        for (Contacts c : contacts) {
            System.out.println(i++ + ". " + c.getName() + " | " + c.getPhone() + " | " + c.getEmail());
        }
    }

    public void addContact(String name, String phone, String email) {
        if (!Pattern.matches(NAME_REGEX, name)) {
            System.out.println("Invalid name! Only alphabets and spaces allowed.");
            return;
        }
        if (!Pattern.matches(PHONE_REGEX, phone)) {
            System.out.println("Invalid phone number! Must be 10 digits.");
            return;
        }
        if (!Pattern.matches(EMAIL_REGEX, email)) {
            System.out.println("Invalid email format!");
            return;
        }

        contacts.add(new Contacts(name, phone, email));
        csvHandler.saveContacts(contacts);
        System.out.println("Contact added successfully!");
    }

    // Update contact
    public void updateContact(String name) {
        Scanner sc = new Scanner(System.in);
        for (Contacts c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                System.out.print("New name (press Enter to skip): ");
                String newName = sc.nextLine();
                if (!newName.isEmpty()) {
                    if (!Pattern.matches(NAME_REGEX, newName)) {
                        System.out.println("Invalid name format!");
                        return;
                    }
                    c.setName(newName);
                }

                System.out.print("New phone (press Enter to skip): ");
                String newPhone = sc.nextLine();
                if (!newPhone.isEmpty()) {
                    if (!Pattern.matches(PHONE_REGEX, newPhone)) {
                        System.out.println("Invalid phone number! Must be 10 digits.");
                        return;
                    }
                    c.setPhone(newPhone);
                }

                System.out.print("New email (press Enter to skip): ");
                String newEmail = sc.nextLine();
                if (!newEmail.isEmpty()) {
                    if (!Pattern.matches(EMAIL_REGEX, newEmail)) {
                        System.out.println("Invalid email format!");
                        return;
                    }
                    c.setEmail(newEmail);
                }

                csvHandler.saveContacts(contacts);
                System.out.println("Contact updated successfully!");
                return;
            }
        }
        System.out.println("Contact not found!");
    }

    // Delete contact
    public void deleteContact(String name) {
        Iterator<Contacts> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            Contacts c = iterator.next();
            if (c.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                csvHandler.saveContacts(contacts);
                System.out.println("Contact deleted!");
                return;
            }
        }
        System.out.println("Contact not found!");
    }

    // Search contact
    public void searchContact(String keyword) {
        boolean found = false;
        for (Contacts c : contacts) {
            if (c.getName().equalsIgnoreCase(keyword) || c.getPhone().equals(keyword)) {
                System.out.println("Found: " + c.getName() + " | " + c.getPhone() + " | " + c.getEmail());
                found = true;
            }
        }
        if (!found) System.out.println("No contact found with given keyword.");
    }
}
