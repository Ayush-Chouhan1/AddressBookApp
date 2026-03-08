package com.addressbookapp.addressbookapp.service;

import com.addressbookapp.addressbookapp.model.Contact;


import java.util.*;
import java.util.Comparator;

public class AddressBook {

	// List to store contacts
		ArrayList<Contact> contactList = new ArrayList<>();

		// Method to add contact
		public void addContact(Contact contact) {

		    boolean duplicate = contactList.stream()
		            .anyMatch(c -> c.equals(contact));

		    if (duplicate) {
		        System.out.println("Duplicate contact found. Contact not added.");
		    } else {
		        contactList.add(contact);
		        System.out.println("Contact Added Successfully");
		    }
		}
		
		
		// Edit contact
		public void editContact(String name, String newCity, String newPhone) {

		    for (Contact c : contactList) {

		        if (c.getFirstName().equals(name)) {

		            c.setCity(newCity);
		            c.setPhoneNumber(newPhone);

		            System.out.println("Contact updated successfully");
		            return;
		        }
		    }

		    System.out.println("Contact not found");
		}

		// Display contact
		public void displayContacts() {

		    for (Contact c : contactList) {
		        System.out.println(c);
		    }
		}
		
		// Contact delete 
		public void deleteContact(String name) {

		    boolean removed = contactList.removeIf(c -> c.getFirstName().equals(name));

		    if (removed) {
		        System.out.println("Contact deleted successfully");
		    } else {
		        System.out.println("Contact not found");
		    }
		}
		
		
		public List<Contact> getContacts() {
		    return contactList;
		}
		
		public void sortContactsByName() {

		    contactList.stream()
		            .sorted(Comparator.comparing(Contact::getFirstName))
		            .forEach(System.out::println);
		}
		
		// Sort contact by city
		public void sortContactsByCity() {

		    contactList.stream()
		            .sorted(Comparator.comparing(Contact::getCity))
		            .forEach(System.out::println);
		}
		
		// Sort contact by state 
		public void sortContactsByState() {

		    contactList.stream()
		            .sorted(Comparator.comparing(Contact::getState))
		            .forEach(System.out::println);
		}
		
		// Sort contact by zip
		public void sortContactsByZip() {

		    contactList.stream()
		            .sorted(Comparator.comparing(Contact::getZip))
		            .forEach(System.out::println);
		}

}