//Level 3 - Task 3: Console-based library management system

package com.Level3.code;

import java.util.*;
import java.io.*;

public class LibraryManagementSystem {

	
	static ArrayList<BookLibrary> bookList = new ArrayList<>();
	
	public static void main(String[] args) throws Exception {
		System.out.println("--- Library Menu ---");
		
		loadFromFile();
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1. Add Book");
			System.out.println("2. View All Books");
			System.out.println("3. Issue Book");
			System.out.println("4. Return Book");
			System.out.println("5. Exit");
			System.out.println("\nEnter your option :");
			int ask = sc.nextInt();
			sc.nextLine();
			
			switch(ask)
			{
				case 1:
					addBook(sc);
					saveToFile();// Auto save
					break;
				case 2:
					viewBooks();
					break;
				case 3:
					issueBook(sc);
					break;
				case 4:
					returnBook(sc);
					break;
				case 5:
					saveToFile();
                    System.out.println("Your data is saved....");
                    sc.close();
                    return;				
				default:
					System.out.println("Invalid Choice!");
			}
		}
	}
	
	// to add book
	static void addBook(Scanner sc) {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        BookLibrary b = new BookLibrary(id, name, author, "Available");
        bookList.add(b);
        //System.out.println(bookList);
        System.out.println("\nBook Added Successfully!");
    }
	
	// show all books 
	static void viewBooks()
	{
        System.out.println("----- Book List -----\n");
		for(BookLibrary b : bookList)
		{
			System.out.println("ID: " + b.id + ", Name: " + b.name + ", Author: " + b.author + ", Status: " + b.status);
		}
		if(bookList.isEmpty())
		{
			System.out.println("Book not available");
			return;
		}
	}
	
	// Issue book if available
	static void issueBook(Scanner sc)
	{
		System.out.print("Enter Book ID to issue: ");
		int id = sc.nextInt();
		for(BookLibrary b : bookList)
		{
			if(b.status.equals("Available") && b.id == id)
			{
				b.status = "Book Issued";
		        System.out.println("\nBook issued Successfully!");
				return;
			}
		}
		System.out.println("Book not available - Not issued!");
	}
	
	// return book / validations - status check
	static void returnBook(Scanner sc)
	{
		System.out.println("Enter book Id to Return :");
		int id = sc.nextInt();
		for(BookLibrary b : bookList)
		{
			if(b.status.equals("Book Issued") && b.id == id)
			{
				b.status = "Available";
				System.out.println("Book Returned Successfully!");
				return;
			}
		}
		System.out.println("Can't return book - (Not Issued)");
	}
	
	// save all data to file
	static void saveToFile() throws IOException
	{
		BufferedWriter bw = new BufferedWriter(new FileWriter("bookStore.txt"));
	    for (BookLibrary b : bookList) {
	        bw.write(b.id + "," + b.name + "," + b.author + "," + b.status);
	        bw.newLine();
	    }
	    bw.close();
	}
	
	// To load all data from file / data not lost when exit
	static void loadFromFile() throws Exception
	{
		File f = new File("bookStore.txt");

		if(!f.exists())
		{
			return;
		}
		BufferedReader br = new BufferedReader(new FileReader(f));
	    String str;

	    while((str = br.readLine()) != null)
	    {
	        String[] data = str.split(",");
	        int id = Integer.parseInt(data[0]);
	        String name = data[1];
	        String author = data[2];
	        String status = data[3];

	        bookList.add(new BookLibrary(id, name, author, status));
	    }
	    br.close();
	}
}


// Another class constructor Model - MVC
class BookLibrary {
	
	int id;
	String name;
	String author;
	String status;
	
	BookLibrary(int id, String name, String author, String status)
	{
		this.id = id;
		this.name = name;
		this.author = author;
		this.status = status;
	}
}