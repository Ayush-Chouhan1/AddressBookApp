package com.addressbookapp.addressbookapp.service;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Collectors;


import com.addressbookapp.addressbookapp.model.Contact;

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
    
    // Search by city or state 
    public void searchByCityOrState(String keyword) {

        addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(contact -> contact.getCity().equalsIgnoreCase(keyword)
                        || contact.getState().equalsIgnoreCase(keyword))
                .forEach(System.out::println);
    }
    
    // View person by city
    public void viewPersonsByCity() {

        Map<String, List<Contact>> cityMap =
                addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(Contact::getCity));

        cityMap.forEach((city, contacts) -> {

            System.out.println("\nCity: " + city);

            contacts.forEach(System.out::println);

        });
    }
    
    // view person by state
    public void viewPersonsByState() {

        Map<String, List<Contact>> stateMap =
                addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(Contact::getState));

        stateMap.forEach((state, contacts) -> {

            System.out.println("\nState: " + state);

            contacts.forEach(System.out::println);

        });
    }
    
    // Count contact by city 
    public void countContactsByCity() {

        Map<String, Long> cityCount =
                addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(Contact::getCity, Collectors.counting()));

        cityCount.forEach((city, count) ->
                System.out.println(city + " -> " + count + " contacts"));
    }
    
    public void countContactsByState() {

        Map<String, Long> stateCount =
                addressBooks.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(Contact::getState, Collectors.counting()));

        stateCount.forEach((state, count) ->
                System.out.println(state + " -> " + count + " contacts"));
    }
}