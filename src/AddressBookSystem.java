import java.util.HashMap;

public class AddressBookSystem {

    HashMap<String, AddressBook>
            addressBookMap =
            new HashMap<>();

    // ADD ADDRESS BOOK

    public void addAddressBook(
            String name) {

        addressBookMap.put(
                name,
                new AddressBook()
        );

        System.out.println(
                "Address Book Added : "
                        + name
        );
    }

    // GET ADDRESS BOOK

    public AddressBook getAddressBook(
            String name) {

        return addressBookMap.get(name);
    }
}