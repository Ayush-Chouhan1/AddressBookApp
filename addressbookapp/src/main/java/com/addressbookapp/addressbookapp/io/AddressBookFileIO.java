package com.addressbookapp.addressbookapp.io;


import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.addressbookapp.addressbookapp.model.Contact;

public class AddressBookFileIO {

    public void writeContactsToFile(List<Contact> contacts) {

        try {

            FileWriter writer = new FileWriter("addressbook.txt");

            for (Contact contact : contacts) {

                writer.write(contact.toString());
                writer.write("\n");

            }

            writer.close();

            System.out.println("Contacts successfully written to file.");

        } catch (IOException e) {

            System.out.println("Error writing file: " + e.getMessage());

        }
    }
}