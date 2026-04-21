//Level 1 – Task 4: Generate a secure random password based on user preferences
package com.Level1.code;

import java.util.*;
import java.security.SecureRandom;

public class SecureRandomPswd {

	public static void main(String[] args)
	{
		String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		String pswd = "";
		
		System.out.println("Enter passwords length :");

		Scanner sc = new Scanner(System.in);
		int length = sc.nextInt();
		//Random r = new Random();
		SecureRandom r = new SecureRandom();
		
		
		for(int i = 0; i < length; i++)
		{
			pswd += str.charAt(r.nextInt(str.length()));
		}
		System.out.println("Your random password is : " + pswd);
		
		sc.close();
		
	}
}
