//Level 2 - Task 4: Build a personal expense tracker with file storage

package com.Level2.code;

import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.awt.Desktop;

public class PersonalExpanseTracker {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("expenses.txt", true);

        System.out.print("Enter expense name: ");
        String name = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

		String time = new SimpleDateFormat("EEE dd MMM yyyy HH-mm-ss").format(new Date());
        fw.write(name + "," + amount + "," + "Food" + "," + time + "\n");
        fw.close();
        
        
        // save file to desktop and opens it
        File file = new File("expenses.txt");
        Desktop.getDesktop().open(file);

        System.out.println("Expense saved!");
        
        
        //calculate total expense
        double total = 0;
        Scanner fileScanner = new Scanner(new File("expenses.txt"));
        while(fileScanner.hasNextLine())
        {
        	String str = fileScanner.nextLine();
        	if(!str.isEmpty())
        	{
        		String[] str1 = str.split(",");
        		if(str1.length > 1)
        		{
        			total += Double.parseDouble(str1[1]);
        		}
        	}
        }
        fileScanner.close();
        sc.close();

        System.out.println("Your Total Expenses Amount = " + total);

    }
}
	
