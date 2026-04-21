//Level 1 – Task 2: Create a temperature converter (Celsius ↔ Fahrenheit)
package com.Level1.code;

import java.util.*;

public class TempConvert {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Temperature :");
		double rd = sc.nextDouble();
		
		
		System.out.println("Converting celsius -> fahrenheit");
		double cf = (rd * 9/5) + 32;
		System.out.println("The temperture is " + cf +" \u00B0F");
		
		
		System.out.println("\nConverting fahrenheit -> Celsius");
		double fc = (rd - 32) * 5/9;
		System.out.printf("Temperature is %.2f \u00B0C\n", fc);
		
		sc.close();
	}

}
