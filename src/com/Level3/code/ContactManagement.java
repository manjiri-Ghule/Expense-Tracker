//Level 3 - Task 1: Contact management system using classes and ArrayLists

package com.Level3.code;

import java.util.*;

public class ContactManagement {

	public static void main(String[] args) {

		System.out.println("Welcome to Phone Book...");
		Scanner sc = new Scanner(System.in);
		ArrayList<Book> arrlist = new ArrayList<>();

		String ask;
		// add contact
		do {
			System.out.print("Name: ");
			String name = sc.nextLine();

			System.out.print("PhoneNo: ");
			String phone = sc.nextLine();

			arrlist.add(new Book(name, phone));

			// Display contacts
			System.out.println("\nSaved Contacts:");
			for (Book c : arrlist) {
				System.out.println(c.name + " - " + c.phone);
			}

			// After 2 contacts → Show search option
			if (arrlist.size() >= 2) {
				System.out.print("\nDo you want to search? (yes/no): ");
				String search = sc.nextLine();

				if (search.equalsIgnoreCase("yes")) {
					System.out.print("Search name: ");
					String s = sc.nextLine();

					boolean found = false;

					for (Book c : arrlist) {
						if (c.name.equalsIgnoreCase(s)) {
							System.out.println("Found your searched contact: " + c.name + " - " + c.phone);
							found = true;
						}
					}
					if (!found) {
						System.out.println("Contact not found");
					}
				}
			} else {
				System.out.println("\nOnly one contact available. Search not required.");
			}

			// Always ask and add more
			System.out.print("\nWant to add more contacts? (yes/no): ");
			ask = sc.nextLine();

		} while (ask.equalsIgnoreCase("yes"));
		System.out.println("Thank You!");
		sc.close();
	}
}

class Book {
	String name;
	String phone;

	Book(String name, String phone) {
		this.name = name;
		this.phone = phone;
	}
}
