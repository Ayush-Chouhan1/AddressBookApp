package com.addressbookapp.addressbookapp;

import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.addressbookapp.addressbookapp.io.AddressBookFileIO;

import com.addressbookapp.addressbookapp.model.Contact;
import com.addressbookapp.addressbookapp.service.AddressBook;
import com.addressbookapp.addressbookapp.service.AddressBookSystem;
import com.addressbookapp.addressbookapp.io.AddressBookCSVIO;
import com.addressbookapp.addressbookapp.io.AddressBookJSONIO;
import com.addressbookapp.addressbookapp.database.AddressBookDBService;

@SpringBootApplication
public class AddressbookappApplication {

	public static void main(String[] args) {
		
	//	SpringApplication.run(AddressbookappApplication.class, args);
		
		Scanner scanner = new Scanner(System.in);
		AddressBookSystem system = new AddressBookSystem();

		system.createAddressBook("default");

		AddressBook addressBook = system.getAddressBook("default");
		AddressBookFileIO fileIO = new AddressBookFileIO();
		AddressBookCSVIO csvIO = new AddressBookCSVIO();
		AddressBookJSONIO jsonIO = new AddressBookJSONIO();
		AddressBookDBService dbService = new AddressBookDBService();

		while (true) {

		    System.out.println("\nAddress Book Menu");
		    System.out.println("1. Add Contact");
		    System.out.println("2. Edit Contact");
		    System.out.println("3. Delete Contact");
		    System.out.println("4. Display Contacts");
		    System.out.println("5. Exit");
		    System.out.println("6. Search by City or State");
		    System.out.println("7. View Persons by City");
		    System.out.println("8. View Persons by State");
		    System.out.println("9. Count Contacts by City");
		    System.out.println("10. Count Contacts by State");
		    System.out.println("11. Sort Contacts by Name");
		    System.out.println("12. Sort Contacts by City");
		    System.out.println("13. Sort Contacts by State");
		    System.out.println("14. Sort Contacts by Zip");
		    System.out.println("15. Save Contacts to File");
		    System.out.println("16. Save Contacts to CSV");
		    System.out.println("17. Save Contacts to JSON");
		    System.out.println("18. Retrieve Contacts from Database");
		    System.out.println("19. Update Contact Phone in Database");
		    System.out.println("20. Retrieve Contacts by Date Range");
		    System.out.println("21. Count Contacts by City (DB)");
		    System.out.println("22. Count Contacts by State (DB)");
		    System.out.println("23. Add Contact to Database");
		    System.out.println("24. Add Multiple Contacts to Database (Multithreading)");
		    System.out.print("Enter your choice: ");
		    int choice = Integer.parseInt(scanner.nextLine());

		    switch (choice) {

		        case 1:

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

		            Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);

		            addressBook.addContact(contact);
		            break;

		        case 2:

		            System.out.print("Enter name to edit: ");
		            String name = scanner.nextLine();

		            System.out.print("Enter new city: ");
		            String newCity = scanner.nextLine();

		            System.out.print("Enter new phone number: ");
		            String newPhone = scanner.nextLine();

		            addressBook.editContact(name, newCity, newPhone);
		            break;

		        case 3:

		            System.out.print("Enter name to delete: ");
		            String deleteName = scanner.nextLine();

		            addressBook.deleteContact(deleteName);
		            break;

		        case 4:

		            addressBook.displayContacts();
		            break;

		        case 5:
		            System.out.println("Exiting program...");
		            scanner.close();
		            return;
		            
		        case 6:

		            System.out.print("Enter city or state to search: ");
		            String keyword = scanner.nextLine();

		            system.searchByCityOrState(keyword);

		            break;
		        case 7:

		            system.viewPersonsByCity();
		            break;

		        case 8:

		            system.viewPersonsByState();
		            break;
		            
		        case 9:

		            system.countContactsByCity();
		            break;

		        case 10:

		            system.countContactsByState();
		            break;
		        case 11:

		            addressBook.sortContactsByName();
		            break;
		        case 12:

		            addressBook.sortContactsByCity();
		            break;

		        case 13:

		            addressBook.sortContactsByState();
		            break;

		        case 14:

		            addressBook.sortContactsByZip();
		            break;
		        case 15:

		            fileIO.writeContactsToFile(addressBook.getContacts());
		            break;
		        case 16:

		            csvIO.writeContactsToCSV(addressBook.getContacts());
		            break;
		        case 17:

		            jsonIO.writeContactsToJSON(addressBook.getContacts());
		            break;
		        case 18:

		            List<Contact> dbContacts = dbService.getAllContacts();

		            dbContacts.forEach(System.out::println);

		            break;
		        case 19:

		            System.out.print("Enter first name of contact to update: ");
		            String updateName = scanner.nextLine();

		            System.out.print("Enter new phone number: ");
		            String updatedPhone = scanner.nextLine();

		            dbService.updateContactPhone(updateName, updatedPhone);

		            break;
		            
		        case 20:

		            System.out.print("Enter start date (YYYY-MM-DD): ");
		            String startDate = scanner.nextLine();

		            System.out.print("Enter end date (YYYY-MM-DD): ");
		            String endDate = scanner.nextLine();

		            List<Contact> contacts = dbService.getContactsByDateRange(startDate, endDate);

		            contacts.forEach(System.out::println);

		            break;
		            
		        case 21:
		            dbService.countContactsByCity();
		            break;

		        case 22:
		            dbService.countContactsByState();
		            break;
		            
		        case 23:

		            System.out.print("Enter First Name: ");
		            String dbFirstName = scanner.nextLine();

		            System.out.print("Enter Last Name: ");
		            String dbLastName = scanner.nextLine();

		            System.out.print("Enter Address: ");
		            String dbAddress = scanner.nextLine();

		            System.out.print("Enter City: ");
		            String dbCity = scanner.nextLine();

		            System.out.print("Enter State: ");
		            String dbState = scanner.nextLine();

		            System.out.print("Enter Zip: ");
		            String dbZip = scanner.nextLine();

		            System.out.print("Enter Phone Number: ");
		            String dbPhone = scanner.nextLine();

		            System.out.print("Enter Email: ");
		            String dbEmail = scanner.nextLine();

		            Contact newContact = new Contact(
		                    dbFirstName,
		                    dbLastName,
		                    dbAddress,
		                    dbCity,
		                    dbState,
		                    dbZip,
		                    dbPhone,
		                    dbEmail
		            );

		            dbService.addContact(newContact);

		            break;
		            
		        case 24:

		            List<Contact> newContacts = new ArrayList<>();

		            System.out.print("How many contacts do you want to add? ");
		            int count = Integer.parseInt(scanner.nextLine());

		            for (int i = 0; i < count; i++) {

		                System.out.println("\nEnter details for Contact " + (i + 1));

		                System.out.print("First Name: ");
		                String first = scanner.nextLine();

		                System.out.print("Last Name: ");
		                String last = scanner.nextLine();

		                System.out.print("Address: ");
		                String addr = scanner.nextLine();

		                System.out.print("City: ");
		                String cityVal = scanner.nextLine();

		                System.out.print("State: ");
		                String stateVal = scanner.nextLine();

		                System.out.print("Zip: ");
		                String zipVal = scanner.nextLine();

		                System.out.print("Phone: ");
		                String phoneVal = scanner.nextLine();

		                System.out.print("Email: ");
		                String emailVal = scanner.nextLine();

		                Contact newContactx = new Contact(
		                        first, last, addr, cityVal, stateVal, zipVal, phoneVal, emailVal
		                );

		                newContacts.add(newContactx);
		            }

		            dbService.addMultipleContacts(newContacts);

		            break;

		        default:

		            System.out.println("Invalid choice.");
		    }
		}
		
	}

}
