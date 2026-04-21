//Level 3 - Task 4: Timestamped log file generator

package com.Level3.code;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;

public class TimestampedLogFile {

	public static void main(String[] args) 
	{
		logWriteToFile("Application Started");
		//logWriteToFile("Processing...");
	}
	
	static void logWriteToFile(String str)
	{
		try
		{
			//DateTimeFormatter  dt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // without T between dateTime
			//String time1 = LocalDateTime.now().format(dt);
						
			FileWriter fw = new FileWriter("logFile.txt", true);
			fw.write("\nUser Logged In : " + LocalDateTime.now() + " - " + str + "\n");
			fw.close();
			
			System.out.println("Log saved!");
		}
		catch (IOException e) 
		{
			System.out.println("Error writing log");
			e.printStackTrace();
		}
	}
}
