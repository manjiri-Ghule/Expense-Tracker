//Level 5 - Task 3: CSV-based inventory management system

package com.Level5.code;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CSVInventryManagement {

	static final String file = "Product_Inventory1.csv"; // globle var

	static Map<Integer, Product> map = new HashMap<>(); // map for fast retrival

	public static void main(String[] args) throws IOException {

		System.out.println("      ---- Menu of Inventry ----");
		Scanner sc = new Scanner(System.in);

		loadFromCSV();
		
		while (true) {
			try {
				System.out.println("\n1. Add Product with detail");
				System.out.println("2. View All products");
				System.out.println("3. Search Product");
				System.out.println("4. Update Product");
				System.out.println("5. Delete Product");
				System.out.println("6. Save & Exit\n");

				System.out.print("Enter your choice: ");
				int ask = sc.nextInt();
				sc.nextLine();

				switch (ask) {
				case 1:
					addProduct(sc);
					break;
				case 2:
					viewProducts(ask);
					break;
				case 3:
					searchProduct(sc);
					break;
				case 4:
					modifyProduct(sc);
					break;
				case 5:
					deleteProduct(sc);
					break;
				case 6:
					saveData();
					System.out.println("Data saved. Exiting...");
					return;
				default:
					System.out.println("Invalid Info!");
				}
			}catch(Exception e){
				e.printStackTrace();
				System.out.println("Invalid input! Try again.");
				sc.nextLine();
			}
		}
	}

	static void modifyProduct(Scanner sc) {
		System.out.print("Enter id to Update : ");
        int id = sc.nextInt();
        
        if(map.containsKey(id))
        {
        	Product p = map.get(id);
        	System.out.print("Enter new quantity: ");
            int quantity = sc.nextInt();
            p.quantity = quantity;
    		p.stock = (quantity > 0) ? "Available" : "Out of Stock";

			System.out.println("\nProduct Updated Successfully!");
        }
        else
        {
			System.out.println("Can't update.... Product not fount!");
        }
	}

	static void deleteProduct(Scanner sc) {
		System.out.print("Enter id to Delete : ");
		int id = sc.nextInt();
		
		if(map.remove(id) != null)
		{
			System.out.println("Product Removed..... ");
		}
		else
		{
			System.out.println("Product not found..... ");
		}
	}

	static void searchProduct(Scanner sc) {
		System.out.println("Enter id to Search : ");
		int id = sc.nextInt();
		if(map.containsKey(id))
		{
			System.out.println("Found your search : " + map.get(id));
		}
		else
		{
			System.out.println("Product not found....Sorry! ");
		}
	}

	static void loadFromCSV() {
		try
		{
			File f = new File(file);
			if(!f.exists()) return;
						
			BufferedReader br = new BufferedReader(new FileReader(f));
			String str;
			
			while((str = br.readLine()) != null)
			{
				String[] s = str.split(",");
				
				int id = Integer.parseInt(s[0]);
				String name = s[1];
				double price = Double.parseDouble(s[2]);
				int quantity = (int) Double.parseDouble(s[3]);
				String status = s[4];
				String stock = s[5];
				
				map.put(id, new Product(id, name, price, quantity, status, stock));
			}
			br.close();
		}
		catch(Exception e)
		{
			System.out.println("Error loading from file....");
			e.printStackTrace();
		}
	}

	static void saveData() throws IOException{
		BufferedWriter bw = new BufferedWriter(new FileWriter(file));
		for(Product p : map.values())
		{
			bw.write(p.id + "," + p.name + "," + p.price + "," + p.quantity + "," + p.status + "," + p.stock);
			bw.newLine();
		}
		bw.close();
	}

	static void viewProducts(int quantity) {
		if(map.isEmpty())
		{
			System.out.println("Product not found....");
			return;
		}
		System.out.println("\n..... Product view list ....\n");
		System.out.printf("%-5s %-12s %-10s %-10s %-12s %-12s\n", "ID", "Name", "Price", "Qty", "Status", "Stock");
		for(Product p : map.values())
		{
			//System.out.println(p);
			System.out.printf("%-5d %-12s %-10.2f %-10d %-12s %-12s\n", p.id, p.name, p.price, p.quantity, p.status, p.stock);
		}
	}

	static void addProduct(Scanner sc) 
	{
		System.out.print("Enter Id : ");
		int id = sc.nextInt();
		sc.nextLine();

		if(map.containsKey(id)) {
		    System.out.println("ID already exists!"); // validations
		    return;
		}
		
		System.out.print("Enter name : ");
		String name = sc.nextLine();

		System.out.print("Enter price : ");
		double price = sc.nextDouble();

		System.out.print("Enter quantity : ");
		int quantity = sc.nextInt();
		map.put(id, new Product(id, name, price, quantity, "Selling", "Available"));

		System.out.println("\nProduct added successfully! ");
	}
}
// Model class - MVC Pattern
class Product 
{
	int id;
	String name;
	double price;
	int quantity;
	String status;
	String stock;

	Product(int id, String name, double price, int quantity, String status, String stock)
	{
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.status = status;
		//this.stock = stock;
		this.stock = (quantity > 0) ? "Available" : "Out Of Stock!"; // validations
	}
	public String toString() {
        return id + "  " + name + "  " + price + "  " + quantity + "  " + status + "  " + stock;
    }
}
