package com.addressbookapp.addressbookapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AddressbookappApplication {

	public static void main(String[] args) {
		System.out.println("Welcome to address book application");
		SpringApplication.run(AddressbookappApplication.class, args);
	}

}
