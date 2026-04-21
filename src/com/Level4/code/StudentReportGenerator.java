//Level 4 - Task 3: Student report generator with formatted output

package com.Level4.code;

import java.io.*;
import java.util.*;

public class StudentReportGenerator {
	
	static final String file = "StudReportCard.txt";		
	
	public static void main(String[] args) throws Throwable {
		
		System.out.println("---- Student Report Card ----\n");

		ArrayList<ReportCard> arrayList = new ArrayList<>();

		loadData(arrayList); // here call method coz we want old data with current data
		
	    takeInput(arrayList);
	    
	    saveData(arrayList); 
	    
	    printReport(arrayList); 
		//sc.close();
	}
	
	static void takeInput(ArrayList<ReportCard> arrayList) throws Exception
	{
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
				
		
		System.out.print("Enter Roll No: ");
		int roll = sc.nextInt();
		sc.nextLine(); // it clears buffer

		System.out.print("Enter Name: ");
		String name = sc.nextLine();

		System.out.print("Enter number of subjects: ");
		int n = sc.nextInt();

		int[] marks = new int[n];

		for(int i = 0; i < n; i++)
		{
		    System.out.print("Enter subject " + (i + 1) + ": ");
		    marks[i] = sc.nextInt();
		}

		ReportCard r = new ReportCard(roll, name, marks);
		arrayList.add(r);

		//saveData(arrayList); // auto save
		System.out.println("\nStudent added successfully!");
	}

	static void saveData(ArrayList<ReportCard> list) throws Exception {
	    BufferedWriter bw = new BufferedWriter(new FileWriter(file));

	    for (ReportCard r : list) {
	        bw.write(r.roll + "," + r.name);

	        for(int m : r.marks){
	            bw.write("," + m);  // this is for 3 marks
	        }

	        bw.newLine();
	    }

	    bw.close();
	}
	// Load from file
	static void loadData(ArrayList<ReportCard> list) throws Exception {
	    File f = new File(file);
	    if (!f.exists()) return;

	    BufferedReader br = new BufferedReader(new FileReader(file));
	    String line;

	    while ((line = br.readLine()) != null) 
	    {
	        String[] data = line.split(",");

	        int roll = Integer.parseInt(data[0]);
	        String name = data[1];

	        int[] marks = new int[data.length - 2];

	        for (int i = 2; i < data.length; i++)
	        {
	            marks[i - 2] = Integer.parseInt(data[i]);
	        }

	        list.add(new ReportCard(roll, name, marks));
	    }

	    br.close();
	}
	
	static void printReport(ArrayList<ReportCard> list) throws Exception
	{
	    System.out.println("\n----- Student Report -----");
	    System.out.printf("%-10s %-15s %-10s %-12s %-10s\n", "RollNo", "Name", "Total", "Percentage", "Grade");

	    BufferedWriter bw = new BufferedWriter(new FileWriter("FinalReport.txt"));

	    bw.write("----- Student Report -----\n");
	    bw.write("RollNo   Name   Total   Percentage   Grade\n");

	    for (ReportCard r : list)
	    {
	        System.out.printf("%-10d %-15s %-10d %-12.2f %-10s\n", r.roll, r.name, r.total(), r.percentage(), r.grade());

	        bw.write(r.roll + "   " + r.name + "   " + r.total() + "   " + r.percentage() + "   " + r.grade() + "\n");
	    }
	    bw.close();
	}

}


// class 2
class ReportCard
{
	int roll;
	String name;
	int[] marks;
	
	ReportCard(int roll, String name, int[] marks)
	{
		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}
	
	
	int total()
	{
		int sum = 0;
		for(int i : marks)
		{
			sum += i;
		}
		return sum;
	}
	
	
	double percentage()
	{
		return total() / (double)marks.length;
	}
	
	String grade()
	{
		double avg = percentage();
		if(avg >= 85)
		{
			return "A";
		}
		else if(avg >= 60)
		{
			return "B";
		}
		else if(avg >= 35)
		{
			return "C";
		}
		else
		{
		 return "Fail";
		}
	}
}
