package com.addressbookapp.addressbookapp.io;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.addressbookapp.addressbookapp.model.Contact;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class AddressBookJSONIO {

    public void writeContactsToJSON(List<Contact> contacts) {

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter("addressbook.json")) {

            gson.toJson(contacts, writer);

            System.out.println("Contacts successfully written to JSON file.");

        } catch (IOException e) {

            System.out.println("Error writing JSON file: " + e.getMessage());
        }
    }
}