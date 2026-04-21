//Level 3 - Task 2: Student record system with file-based persistence

package com.Level3.code;

import java.util.*;
import java.io.*;

public class StudentRecordFile {

	static final String file = "Students.txt";

	public static void main(String[] args) throws IOException{
		Scanner sc = new Scanner(System.in);
		System.out.println("---- Students Record ----");
		
		File f = new File(file);
	    if (!f.exists())
	    {
	        f.createNewFile();
	    }
		
		while(true)
		{
			System.out.print("Enter ID:");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Enter Name:");
			String name = sc.nextLine();
			
			System.out.print("Enter Marks:");
			int marks = sc.nextInt();
			
			
			Student s = new Student(id, name, marks);
			
			saveStudent(s);
			System.out.println("Record saved successfully");
			System.out.println(s.id + "," + s.name + "," + s.marks);

            System.out.println("Want to add another record? (yes/no)");
            sc.nextLine();
            String ask = sc.nextLine();

            if (ask.equalsIgnoreCase("no")) {
                break;
            }
	}
		
		System.out.println("\n--- Saved Students Record ---");
        viewStudents();
		
		sc.close();
	}
	// save records to file
	private static void saveStudent(Student s) throws IOException
	{
		FileWriter fw = new FileWriter(file, true);
		fw.write(s.id + "," + s.name + "," + s.marks + "\n");
		fw.close();
	}
	
	//View all students record
	private static void viewStudents() throws IOException
	{
		BufferedReader br = new BufferedReader(new FileReader(file));
		String str;
		
		while((str = br.readLine()) != null)
		{
			String[] data = str.split(",");
			System.out.println("Id - " + data[0] + ", Name - " + data[1] + ", Marks - " + data[2]);
		}
		br.close();
	}
}

class Student
{
	int id;
	String name;
	int marks;
	
	Student(int id, String name, int marks)
	{
		this.id = id;
		this.name = name;
		this.marks = marks;
	}


}
