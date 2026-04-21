//Level 5 - Task 4: Personal utility project combining file handling and data processing

package com.Level5.code;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PersonalUtilityProject {

	static final String file = "PersonalExpenses.txt";
	
    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(System.in);
    	int ask;
		System.out.println("----- Expense Menu -----");

    	do
    	{
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Total Expense");
            System.out.println("5. Category Report");
            System.out.println("6. Delete Expense");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");
            
            ask = sc.nextInt();
            sc.nextLine();
            
            switch (ask)
            {
            	case 1: addExpense(sc); break;
            	case 2: viewExpenses(); break;
            	case 3: searchExpense(sc); break;
            	case 4: totalExpense(); break;
            	case 5: categoryReport(); break;
            	case 6: deleteExpense(sc); break;
            	case 7: System.out.println("Save and Exit..."); break;
            	default: System.out.println("Invalid choice!");
            }
    	}
    	while(ask != 7);
    	sc.close();
    }

	static void deleteExpense(Scanner sc) throws IOException {
		   System.out.print("Enter expense name to delete: ");
	        String delete = sc.nextLine();

	        File f2 = new File(file);
	        List<String> list = new ArrayList<>();

	        Scanner sc5 = new Scanner(f2);

	        while (sc5.hasNextLine()) {
	            String line = sc5.nextLine();
	            if (!line.toLowerCase().contains(delete.toLowerCase())) list.add(line);
	        }
	        sc5.close();

	        FileWriter fw = new FileWriter(f2);
	        for (String l : list) {
	            fw.write(l + "\n");
	        }
	        fw.close();
	        System.out.println("Deleted successfully!");
	    }

	static void categoryReport() throws FileNotFoundException {
		Map<String, Double> map = new HashMap<>();

        Scanner sc4 = new Scanner(new File(file));

        while (sc4.hasNextLine()) {
            String[] d = sc4.nextLine().split(",");

            if (d.length > 2) {
                String cat = d[0];
                double amt = Double.parseDouble(d[1]);

                map.put(cat, map.getOrDefault(cat, 0.0) + amt);
            }
        }

        System.out.println("\n ------ Category-wise View ------");
		System.out.printf("\n%-15s %-9s\n","Expenses Name","Amount");
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
        sc4.close();
	}

	static void totalExpense() throws FileNotFoundException {
		Scanner sc3 = new Scanner(new File(file));
        double total = 0;

        while (sc3.hasNextLine()) {
            String[] data = sc3.nextLine().split(",");

            if(data.length > 1) total += Double.parseDouble(data[1]);
        }
        System.out.println("Total Expense = " + total);
        sc3.close();
	}

	static void searchExpense(Scanner sc) throws FileNotFoundException {
		System.out.print("Enter name to search: ");
        String search = sc.nextLine();
        
        Scanner sc2 = new Scanner(new File(file));
        boolean found = false;

        while (sc2.hasNextLine()) {
            String line = sc2.nextLine();

            if (line.toLowerCase().contains(search.toLowerCase())) {
                System.out.println(line);
                found = true;
            }
        }
        if(!found) System.out.println("No matching expense found!");
        System.out.println("\nFound your search!");
        sc2.close();
	}

	static void viewExpenses() throws Exception{
		File f = new File(file);

        if (!f.exists()){
            System.out.println("No data found!");
            return;
        }
        System.out.println("\n---- View All Expenses ----");
		System.out.printf("\n%-15s %-10s %-8s\n", "Expenses Name", "Amount", "Date");
        Scanner sc1 = new Scanner(f);

        while(sc1.hasNextLine()) {
        	String line = sc1.nextLine();
        	String[] data = line.split(",");
        	if(data.length == 3)
        	{
        		String name = data[0];
        		String amount = data[1];
        		String date = data[2];
        		System.out.printf("%-15s %-10s %-15s\n", name, amount, date);
        	}
        }
        sc1.close();
	}

	static void addExpense(Scanner sc) throws IOException {
        FileWriter fw = new FileWriter(file, true);

        System.out.print("Enter Expenses name: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

		String time = new SimpleDateFormat("EEE dd MMM yyyy HH-mm-ss").format(new Date());
        fw.write(category + "," + amt + "," + time + "\n");
        fw.close();

        System.out.println("\nExpense Added Successfully!");
	}
}