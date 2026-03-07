package com.addressbookapp.addressbookapp.service;

import java.util.*;
import com.addressbookapp.addressbookapp.model.Contact;
public class AddressBook {

	List<Contact> contactList = new ArrayList<>();
	
	public void addContact(Contact contact) {
		contactList.add(contact);
	}
	
	
}
