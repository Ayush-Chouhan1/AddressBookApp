package com.addressbookapp.addressbookapp.model;

import java.util.Objects;


public class Contact {

    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phoneNumber;
    String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public void display() {

        System.out.println(firstName + " " + lastName);
        System.out.println(address + ", " + city);
        System.out.println(state + " " + zip);
        System.out.println(phoneNumber);
        System.out.println(email);

    }
    
    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + city + ", " + state + ", " + phoneNumber;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getCity() {
        return city;
    }
    
    public String getZip() {
        return zip;
    }
    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getState() {
        return state;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Contact contact = (Contact) obj;

        return firstName.equals(contact.firstName) &&
               lastName.equals(contact.lastName);
    } 

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}