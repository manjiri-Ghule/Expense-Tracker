//Level 4 - Task 1: Automated file organizer by file type
package com.Level4.code;

import java.io.File;
import java.util.*;

public class AutomatedFileOrganizer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter folder path: ");
        String str = sc.nextLine();
		
        File folder = new File(str);
        for(File f : folder.listFiles())
        {
        	if(f.isFile())
        	{

                if(f.getName().endsWith(".txt"))
                {
                    move(f, str + "/Documents"); // target folder /Documents
                }
                else
                {
                    move(f, str + "/Others");
                }
            }
        }
        sc.close();
        System.out.println("Done!... Your files are organized");
	}
	// move docs based on condition
	static void move(File f, String folderName)
	{
		File dir = new File(folderName);
        if(!dir.exists())
        {
        	dir.mkdir();
        }
        f.renameTo(new File(dir, f.getName()));
	}

}
