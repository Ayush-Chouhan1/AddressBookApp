package com.addressbookapp.addressbookapp;

import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.addressbookapp.addressbookapp.model.Contact;
import com.addressbookapp.addressbookapp.service.AddressBook;

@SpringBootApplication
public class AddressbookappApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(AddressbookappApplication.class, args);
		
		Scanner scanner = new Scanner(System.in);

		System.out.println("Welcome to Address Book Program");

		System.out.print("Enter First Name: ");
		String firstName = scanner.nextLine();

		System.out.print("Enter Last Name: ");
		String lastName = scanner.nextLine();

		System.out.print("Enter Address: ");
		String address = scanner.nextLine();

		System.out.print("Enter City: ");
		String city = scanner.nextLine();

		System.out.print("Enter State: ");
		String state = scanner.nextLine();

		System.out.print("Enter Zip: ");
		String zip = scanner.nextLine();

		System.out.print("Enter Phone Number: ");
		String phone = scanner.nextLine();

		System.out.print("Enter Email: ");
		String email = scanner.nextLine();

		// UC:2
		Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);

		AddressBook addressBook = new AddressBook();

		addressBook.addContact(contact);
		
		
		
		//UC3
		System.out.println("\nEnter the first name of contact to edit:");
		String name = scanner.nextLine();

		System.out.println("Enter new city:");
		String newCity = scanner.nextLine();

		System.out.println("Enter new phone number:");
		String newPhone = scanner.nextLine();

		addressBook.editContact(name, newCity, newPhone);

		System.out.println("\nUpdated Contacts:");
		addressBook.displayContacts();
		
		
		// UC4
		System.out.println("\nEnter the first name of contact to delete:");
		String deleteName = scanner.nextLine();

		addressBook.deleteContact(deleteName);

		System.out.println("\nContacts after deletion:");
		addressBook.displayContacts();
		
	}

}
