//Level 1 – Task 3: Calculate student grade averages using arrays
package com.Level1.code;

import java.util.*;

public class StudentGrade {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 5 subject marks :");
		
		int [] m = new int [5];
		int marks = 0;
		for(int i = 0; i < m.length; i++)
		{
			m[i] = sc.nextInt();
			marks += m[i];
		}
		
		double avg = marks/5.0;
		System.out.println("Average of marks is :" + avg);
		
		if(avg >= 90) 
		{
			System.out.println("You got - Grade A");
		}
		else if(avg >= 75)
		{
			System.out.println("You got - Grade B");
		}
		else if(avg >= 50)
		{
			System.out.println("You got - Grade C");
		}
		else
		{
			System.out.println("Sorry! you are Failed");
		}
		sc.close();
	}

}
