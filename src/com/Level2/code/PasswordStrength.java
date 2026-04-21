//Level 2 - Task 2: Analyze password strength using validation rules

package com.Level2.code;

import java.util.Scanner;

public class PasswordStrength {
    public static void main(String[] args) {
    	
        System.out.print("Enter password to check strength : ");
        
        Scanner sc = new Scanner(System.in);
        String pwd = sc.nextLine();
        
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special = false;
        
        for(char c : pwd.toCharArray()) 
        {
            if(Character.isUpperCase(c))
            {
            	upper = true;
            }
            else if(Character.isLowerCase(c))
            {
            	lower = true;
            }
            else if(Character.isDigit(c))
            {
            	digit = true;
            }
            else
            {
            	special = true;
            }
        }
        
        if(pwd.length() >= 8 && upper && lower && digit && special) 
        {
            System.out.println("Strong Password");
        }
        else if(pwd.length() >= 6)
        {
            System.out.println("You need to add 8 characters for good Password");
        }
        else
        {
            System.out.println("Weak - Add upper-lower-digit & special characters");
        }
        
        sc.close();
    }
}