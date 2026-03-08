package com.addressbookapp.addressbookapp.database;

import com.addressbookapp.addressbookapp.model.Contact;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressBookDBService {

    private static final String URL = "jdbc:mysql://localhost:3306/addressbook_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public List<Contact> getAllContacts() {

        List<Contact> contacts = new ArrayList<>();

        try {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM contacts");

            while (resultSet.next()) {

                Contact contact = new Contact(
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("address"),
                        resultSet.getString("city"),
                        resultSet.getString("state"),
                        resultSet.getString("zip"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("email")
                );

                contacts.add(contact);
            }

            connection.close();

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }

        return contacts;
    }
    
    // Update contact 
    public void updateContactPhone(String firstName, String newPhone) {

        String query = "UPDATE contacts SET phone_number = ? WHERE first_name = ?";

        try (
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(query)
        ) {

            statement.setString(1, newPhone);
            statement.setString(2, firstName);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Contact updated successfully in database.");
            } else {
                System.out.println("Contact not found in database.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
    
    
    // Contact by date range 
    public List<Contact> getContactsByDateRange(String startDate, String endDate) {

        List<Contact> contacts = new ArrayList<>();

        String query = "SELECT * FROM contacts WHERE date_added BETWEEN ? AND ?";

        try (
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(query)
        ) {

            statement.setString(1, startDate);
            statement.setString(2, endDate);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Contact contact = new Contact(
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("address"),
                        resultSet.getString("city"),
                        resultSet.getString("state"),
                        resultSet.getString("zip"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("email")
                );

                contacts.add(contact);
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }

        return contacts;
    }
    
    // Contact by city 
    public void countContactsByCity() {

        String query = "SELECT city, COUNT(*) AS contact_count FROM contacts GROUP BY city";

        try (
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query)
        ) {

            while (resultSet.next()) {

                String city = resultSet.getString("city");
                int count = resultSet.getInt("contact_count");

                System.out.println(city + " -> " + count + " contacts");
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
    
    // Contact by state
    public void countContactsByState() {

        String query = "SELECT state, COUNT(*) AS contact_count FROM contacts GROUP BY state";

        try (
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query)
        ) {

            while (resultSet.next()) {

                String state = resultSet.getString("state");
                int count = resultSet.getInt("contact_count");

                System.out.println(state + " -> " + count + " contacts");
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
    
    // Add contact 
    public void addContact(Contact contact) {

        String query = "INSERT INTO contacts "
                + "(first_name, last_name, address, city, state, zip, phone_number, email, date_added) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURDATE())";

        try (
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(query)
        ) {

            statement.setString(1, contact.getFirstName());
            statement.setString(2, contact.getLastName());
            statement.setString(3, contact.getAddress());
            statement.setString(4, contact.getCity());
            statement.setString(5, contact.getState());
            statement.setString(6, contact.getZip());
            statement.setString(7, contact.getPhoneNumber());
            statement.setString(8, contact.getEmail());

            statement.executeUpdate();

            System.out.println("Contact successfully added to database.");

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
    
    
    // Multiple contact add 
    public void addMultipleContacts(List<Contact> contacts) {

        contacts.forEach(contact -> {

            Thread thread = new Thread(() -> {

                addContact(contact);

            });

            thread.start();

        });
    }
}