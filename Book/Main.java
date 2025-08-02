package Book;

import java.util.*;

public class Main extends AddressBook {

    public Main(String filename) {
        super(filename);
    }

    public void startMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nAddress Book Menu");
            System.out.println("1. View Contacts");
            System.out.println("2. Add Contact");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewContacts(); 

                case 2 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    addContact(name, phone, email);
                }

                case 3 -> {
                    System.out.print("Enter Name to Update: ");
                    String updateName = sc.nextLine();
                    updateContact(updateName);
                }

                case 4 -> {
                    System.out.print("Enter Name to Delete: ");
                    String deleteName = sc.nextLine();
                    deleteContact(deleteName);
                }

                case 5 -> {
                    System.out.print("Enter Name or Phone to Search: ");
                    String keyword = sc.nextLine();
                    searchContact(keyword);
                }

                case 6 -> System.out.println("Exiting...");

                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    public static void main(String[] args) {
        Main contact = new Main("D:\\contact.csv");
        contact.viewContacts();
        contact.startMenu();
    }
}
