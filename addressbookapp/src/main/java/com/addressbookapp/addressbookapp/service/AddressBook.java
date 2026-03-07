package com.addressbookapp.addressbookapp.service;

import com.addressbookapp.addressbookapp.model.Contact;
import java.util.*;

public class AddressBook {

	// List to store contacts
		ArrayList<Contact> contactList = new ArrayList<>();

		// Method to add contact
		public void addContact(Contact contact) {
			contactList.add(contact);
			System.out.println("Contact Added Successfully");
		}
		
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

		public void displayContacts() {

		    for (Contact c : contactList) {
		        System.out.println(c);
		    }
		}
		
		public void deleteContact(String name) {

		    boolean removed = contactList.removeIf(c -> c.getFirstName().equals(name));

		    if (removed) {
		        System.out.println("Contact deleted successfully");
		    } else {
		        System.out.println("Contact not found");
		    }
		}

}