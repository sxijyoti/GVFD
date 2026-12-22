import java.util.Scanner;

class Contact {
    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phoneNumber;
    String email;

    Contact(String firstName, String lastName, String address, String city,
            String state, String zip, String phoneNumber, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String toString() {
        return firstName + " " + lastName + " | " + address + ", " + city + ", " + state
                + " - " + zip + " | Phone: " + phoneNumber + " | Email: " + email;
    }
}

class AddressBook {
    Contact[] contacts = new Contact[100];
    int count = 0;

    void addContact(Contact contact) {
        if (count >= contacts.length) {
            System.out.println("Address Book is full.");
            return;
        }
        contacts[count++] = contact;
        System.out.println("Contact added successfully.");
    }

    void displayContacts() {
        if (count == 0) {
            System.out.println("Address Book is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(contacts[i]);
        }
    }

    int findIndexByName(String firstName, String lastName) {
        for (int i = 0; i < count; i++) {
            if (contacts[i].firstName.equalsIgnoreCase(firstName)
                    && contacts[i].lastName.equalsIgnoreCase(lastName)) {
                return i;
            }
        }
        return -1;
    }

    void editContact(String firstName, String lastName, Scanner sc) {
        int index = findIndexByName(firstName, lastName);
        if (index == -1) {
            System.out.println("Contact not found.");
            return;
        }

        Contact c = contacts[index];
        System.out.print("Enter new Address: ");
        c.address = sc.nextLine();
        System.out.print("Enter new City: ");
        c.city = sc.nextLine();
        System.out.print("Enter new State: ");
        c.state = sc.nextLine();
        System.out.print("Enter new Zip: ");
        c.zip = sc.nextLine();
        System.out.print("Enter new Phone Number: ");
        c.phoneNumber = sc.nextLine();
        System.out.print("Enter new Email: ");
        c.email = sc.nextLine();

        System.out.println("Contact updated successfully.");
    }

    void deleteContact(String firstName, String lastName) {
        int index = findIndexByName(firstName, lastName);
        if (index == -1) {
            System.out.println("Contact not found.");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            contacts[i] = contacts[i + 1];
        }
        contacts[--count] = null;
        System.out.println("Contact deleted successfully.");
    }
}

public class AddressBookSys {
    static Contact readContactDetails(Scanner sc) {
        System.out.print("First Name: ");
        String firstName = sc.nextLine();
        System.out.print("Last Name: ");
        String lastName = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("State: ");
        String state = sc.nextLine();
        System.out.print("Zip: ");
        String zip = sc.nextLine();
        System.out.print("Phone Number: ");
        String phoneNumber = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        return new Contact(firstName, lastName, address, city, state, zip, phoneNumber, email);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook book = new AddressBook();

        System.out.println("Welcome to Address Book Program");

        while (true) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Contact newContact = readContactDetails(sc);
                    book.addContact(newContact);
                    break;
                case 2:
                    System.out.print("Enter First Name to edit: ");
                    String editFirst = sc.nextLine();
                    System.out.print("Enter Last Name to edit: ");
                    String editLast = sc.nextLine();
                    book.editContact(editFirst, editLast, sc);
                    break;
                case 3:
                    System.out.print("Enter First Name to delete: ");
                    String delFirst = sc.nextLine();
                    System.out.print("Enter Last Name to delete: ");
                    String delLast = sc.nextLine();
                    book.deleteContact(delFirst, delLast);
                    break;
                case 4:
                    book.displayContacts();
                    break;
                case 5:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}