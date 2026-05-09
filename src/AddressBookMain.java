import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println(
                "Welcome To Address Book Program"
        );

        Scanner scanner =
                new Scanner(System.in);

        AddressBookSystem system =
                new AddressBookSystem();

        // CREATE DEFAULT ADDRESS BOOK

        system.addAddressBook("Home");

        AddressBook addressBook =
                system.getAddressBook("Home");

        while (true) {

            System.out.println(
                    "\n===== ADDRESS BOOK MENU ====="
            );

            System.out.println(
                    "1. Add Contact"
            );

            System.out.println(
                    "2. Display Contacts"
            );

            System.out.println(
                    "3. Edit Contact"
            );

            System.out.println(
                    "4. Delete Contact"
            );

            System.out.println(
                    "5. Search By City"
            );

            System.out.println(
                    "6. Search By State"
            );

            System.out.println(
                    "7. View Persons By City"
            );

            System.out.println(
                    "8. View Persons By State"
            );

            System.out.println(
                    "9. Count By City"
            );

            System.out.println(
                    "10. Count By State"
            );

            System.out.println(
                    "11. Exit"
            );

            System.out.println(
                    "Enter Your Choice:"
            );

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:

                    addressBook.addContact();
                    break;

                case 2:

                    addressBook.displayContacts();
                    break;

                case 3:

                    System.out.println(
                            "Enter First Name:"
                    );

                    String editName =
                            scanner.nextLine();

                    addressBook.editContact(
                            editName
                    );

                    break;

                case 4:

                    System.out.println(
                            "Enter First Name:"
                    );

                    String deleteName =
                            scanner.nextLine();

                    addressBook.deleteContact(
                            deleteName
                    );

                    break;

                case 5:

                    System.out.println(
                            "Enter City:"
                    );

                    String city =
                            scanner.nextLine();

                    addressBook.searchByCity(
                            city
                    );

                    break;

                case 6:

                    System.out.println(
                            "Enter State:"
                    );

                    String state =
                            scanner.nextLine();

                    addressBook.searchByState(
                            state
                    );

                    break;

                case 7:

                    System.out.println(
                            "Enter City:"
                    );

                    String cityView =
                            scanner.nextLine();

                    addressBook.viewPersonsByCity(
                            cityView
                    );

                    break;

                case 8:

                    System.out.println(
                            "Enter State:"
                    );

                    String stateView =
                            scanner.nextLine();

                    addressBook.viewPersonsByState(
                            stateView
                    );

                    break;

                case 9:

                    System.out.println(
                            "Enter City:"
                    );

                    String countCity =
                            scanner.nextLine();

                    addressBook.countByCity(
                            countCity
                    );

                    break;

                case 10:

                    System.out.println(
                            "Enter State:"
                    );

                    String countState =
                            scanner.nextLine();

                    addressBook.countByState(
                            countState
                    );

                    break;

                case 11:

                    System.out.println(
                            "Exiting Program..."
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}