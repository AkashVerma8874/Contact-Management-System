package ContactManagementSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {

            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Contact");            
            System.out.println("4. Delete Contact");
            System.out.println("5. View All Contacts");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    manager.addContact(name, phone);
                    break;

                case 2:
                    System.out.print("Enter Name to Search: ");
                    name = sc.nextLine();

                    manager.searchContact(name);
                    break;

                case 3:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    manager.updateContact(name, newPhone);
                    break;

                case 4:
                    System.out.print("Enter Name to Delete: ");
                    name = sc.nextLine();

                    manager.deleteContact(name);
                    break;

                case 5:
                    manager.displayContacts();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
            
            }
        }
    }
}