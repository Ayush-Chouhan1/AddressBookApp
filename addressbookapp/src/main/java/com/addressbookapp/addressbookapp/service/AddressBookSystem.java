package com.addressbookapp.addressbookapp.service;


import java.util.*;

public class AddressBookSystem {

    Map<String, AddressBook> addressBooks = new HashMap<>();

    public void createAddressBook(String name) {

        addressBooks.put(name, new AddressBook());

        System.out.println("AddressBook '" + name + "' created.");
    }

    public AddressBook getAddressBook(String name) {

        return addressBooks.get(name);
    }

    public void displayAddressBooks() {

        for (String name : addressBooks.keySet()) {
            System.out.println(name);
        }
    }
}