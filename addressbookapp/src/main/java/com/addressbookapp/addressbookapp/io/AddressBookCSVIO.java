package com.addressbookapp.addressbookapp.io;

import com.opencsv.CSVWriter;
import com.addressbookapp.addressbookapp.model.Contact;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class AddressBookCSVIO {

    public void writeContactsToCSV(List<Contact> contacts) {

        try (CSVWriter writer = new CSVWriter(new FileWriter("addressbook.csv"))) {

            String[] header = {"FirstName","LastName","Address","City","State","Zip","Phone","Email"};
            writer.writeNext(header);

            for (Contact contact : contacts) {

                String[] data = {
                        contact.getFirstName(),
                        contact.getLastName(),
                        contact.getAddress(),
                        contact.getCity(),
                        contact.getState(),
                        contact.getZip(),
                        contact.getPhoneNumber(),
                        contact.getEmail()
                };

                writer.writeNext(data);
            }

            System.out.println("Contacts written to CSV file successfully.");

        } catch (IOException e) {

            System.out.println("Error writing CSV file: " + e.getMessage());

        }
    }
}