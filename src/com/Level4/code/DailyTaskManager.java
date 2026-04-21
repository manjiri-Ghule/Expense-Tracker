//Level 4 - Task 2: Daily task manager with load/save functionality

package com.Level4.code;

import java.io.*;
import java.io.Serializable;
import java.util.*;

public class DailyTaskManager {

	static final String file = "taskData.txt";
	static ArrayList<Task> arr = new ArrayList<>();

	public static void main(String[] args) throws Exception{
		System.out.println("----- Daily Task Manager ----");
		Scanner sc = new Scanner(System.in);
		
		loadAllData();
		while(true)
		{
			System.out.println("\n1. Add Task");
	        System.out.println("2. View Tasks");
	        System.out.println("3. Save and Exit");
	        System.out.println("\nEnter your option :");
	        
	        
	        int ask = sc.nextInt();
	        sc.nextLine();
	        
	        switch(ask)
	        {
	        	case 1:
	        		System.out.print("Enter task : ");
	        		String str = sc.nextLine();
	        		arr.add(new Task(str));
	        		//arr.add(str);
	        		saveTask();
	        		System.out.println("Added your task");
	        		break;
	        	case 2:
	        		System.out.print("\n---- Your All Tasks ----\n");
	        		for(Task t : arr)
	        		{
	        			System.out.println(t);
	        		}
	        		break;
	        	case 3:
	        		saveTask();
	        		System.out.print("Exit.. saved all work!");
	        		sc.close();
	        		return;
	        	default:
	        		System.out.print("Enter something 1. Add Task 2. View Tasks 3. Exit");
	        }
	        
		}	
	}
	

	@SuppressWarnings("unchecked")
	static void loadAllData(){
		try {
			File f = new File(file);
			if(!f.exists()) return;
			
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
			arr = (ArrayList<Task>) ois.readObject();
			ois.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	static void saveTask(){
		try
		{
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
			oos.writeObject(arr);
			oos.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
class Task implements Serializable
{
	String name;
	private static final long serialVersionUID = 1L;
	
	Task(String name)
	{
		this.name = name;
	}
	public String toString()
	{
		return name;
	}
}
