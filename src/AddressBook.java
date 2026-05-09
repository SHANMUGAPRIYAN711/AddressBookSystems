import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class AddressBook {

    ArrayList<Contact> contactList =
            new ArrayList<>();

    HashMap<String,
            ArrayList<Contact>> cityMap =
            new HashMap<>();

    HashMap<String,
            ArrayList<Contact>> stateMap =
            new HashMap<>();

    Scanner scanner =
            new Scanner(System.in);

    // ADD CONTACT

    public void addContact() {

        System.out.println(
                "Enter First Name:"
        );
        String firstName =
                scanner.nextLine();

        // DUPLICATE CHECK

        boolean duplicate =
                contactList.stream()

                        .anyMatch(contact ->

                                contact.firstName
                                        .equals(firstName));

        if (duplicate) {

            System.out.println(
                    "Duplicate Contact Found"
            );

            return;
        }

        System.out.println(
                "Enter Last Name:"
        );
        String lastName =
                scanner.nextLine();

        System.out.println(
                "Enter Address:"
        );
        String address =
                scanner.nextLine();

        System.out.println(
                "Enter City:"
        );
        String city =
                scanner.nextLine();

        System.out.println(
                "Enter State:"
        );
        String state =
                scanner.nextLine();

        System.out.println(
                "Enter Zip:"
        );
        String zip =
                scanner.nextLine();

        System.out.println(
                "Enter Phone Number:"
        );
        String phoneNumber =
                scanner.nextLine();

        System.out.println(
                "Enter Email:"
        );
        String email =
                scanner.nextLine();

        Contact contact =
                new Contact(
                        firstName,
                        lastName,
                        address,
                        city,
                        state,
                        zip,
                        phoneNumber,
                        email
                );

        contactList.add(contact);

        // STORE BY CITY

        cityMap
                .computeIfAbsent(
                        city,
                        k -> new ArrayList<>())
                .add(contact);

        // STORE BY STATE

        stateMap
                .computeIfAbsent(
                        state,
                        k -> new ArrayList<>())
                .add(contact);

        System.out.println(
                "Contact Added Successfully"
        );
    }

    // DISPLAY CONTACTS

    public void displayContacts() {

        if (contactList.isEmpty()) {

            System.out.println(
                    "No Contacts Found"
            );

            return;
        }

        for (Contact contact : contactList) {

            contact.displayContact();
        }
    }

    // EDIT CONTACT

    public void editContact(String name) {

        for (Contact contact : contactList) {

            if (contact.firstName.equals(name)) {

                System.out.println(
                        "Enter New City:"
                );

                contact.city =
                        scanner.nextLine();

                System.out.println(
                        "Contact Updated Successfully"
                );

                return;
            }
        }

        System.out.println(
                "Contact Not Found"
        );
    }

    // DELETE CONTACT

    public void deleteContact(String name) {

        Contact deleteContact = null;

        for (Contact contact : contactList) {

            if (contact.firstName.equals(name)) {

                deleteContact = contact;
            }
        }

        if (deleteContact != null) {

            contactList.remove(deleteContact);

            System.out.println(
                    "Contact Deleted Successfully"
            );

        } else {

            System.out.println(
                    "Contact Not Found"
            );
        }
    }

    // SEARCH BY CITY

    public void searchByCity(String city) {

        System.out.println(
                "\nPersons in City: " + city
        );

        contactList.stream()

                .filter(contact ->
                        contact.city.equals(city))

                .forEach(contact ->
                        contact.displayContact());
    }

    // SEARCH BY STATE

    public void searchByState(String state) {

        System.out.println(
                "\nPersons in State: " + state
        );

        contactList.stream()

                .filter(contact ->
                        contact.state.equals(state))

                .forEach(contact ->
                        contact.displayContact());
    }

    // VIEW PERSONS BY CITY

    public void viewPersonsByCity(String city) {

        ArrayList<Contact> list =
                cityMap.get(city);

        if (list == null) {

            System.out.println(
                    "No Persons Found"
            );

            return;
        }

        for (Contact contact : list) {

            contact.displayContact();
        }
    }

    // VIEW PERSONS BY STATE

    public void viewPersonsByState(String state) {

        ArrayList<Contact> list =
                stateMap.get(state);

        if (list == null) {

            System.out.println(
                    "No Persons Found"
            );

            return;
        }

        for (Contact contact : list) {

            contact.displayContact();
        }
    }

    // COUNT BY CITY

    public void countByCity(String city) {

        long count =
                contactList.stream()

                        .filter(contact ->
                                contact.city.equals(city))

                        .count();

        System.out.println(
                "Number of Persons in "
                        + city + " : "
                        + count
        );
    }

    // COUNT BY STATE

    public void countByState(String state) {

        long count =
                contactList.stream()

                        .filter(contact ->
                                contact.state.equals(state))

                        .count();

        System.out.println(
                "Number of Persons in "
                        + state + " : "
                        + count
        );
    }
}