//Level 1 – Task 1: Display a 3×3 number grid using arrays and check if a number exists
package com.Level1.code;

import java.util.Scanner;

public class DisplayArrayNo
{
    public static void main(String[] args)
    {

        int[][] arr = {{1,3,4},{2,6,7},{3,4,2}};

        for(int[] arr1 : arr) 
        {
            for(int i = 0; i < arr1.length; i++) 
            {
                System.out.print(" " + arr1[i]);
            }
        System.out.println();
        }
        
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number to check if exist or not : ");
        int rd = sc.nextInt();
        boolean exist = false;

        for(int[] arr1 : arr) 
        {
            for(int j = 0; j < arr1.length; j++) 
            {
                if(arr1[j] == rd)
                {
                    exist = true;
                    break;
                }
            }
        }

        if(exist)
        {
            System.out.println("Number Exist In Array");
        }
        else
        {
            System.out.println("Number Not Exist In Array");
        }
        sc.close();
    }
}