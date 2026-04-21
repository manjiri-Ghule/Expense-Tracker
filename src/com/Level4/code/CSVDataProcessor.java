//Level 4 - Task 4: CSV data processor for summaries and analytics

package com.Level4.code;
import java.io.*;
public class CSVDataProcessor {

	public static void main(String[] args) throws Exception{
		int pass = 0, fail = 0, total = 0, count = 0;
		int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        String topperName  = "";

		// create file if not and add data
		File file = new File("studentData.csv");
		if(!file.exists() || file.length() == 0)
		{
			file.createNewFile();
			System.out.println("File studentData.csv created!...\n");
			
			BufferedWriter bw = new BufferedWriter(new FileWriter(file));
			bw.write("101,Manjiri,85\n");
			bw.write("102,Amit,72\n");
			bw.write("103,Neha,34\n");
			bw.write("104,Ankush,80\n");
			bw.write("105,Sanchet,97\n");
			bw.write("106,Nehali,90\n");
			bw.close();
		}
		
        // read CSV and Calculate
		BufferedReader br = new BufferedReader(new FileReader(file));
		
		String str; 
		while((str = br.readLine()) != null)
		{
			String[] split = str.split(",");
			int marks = Integer.parseInt(split[2]);
			
			total += marks;
			count++;
			
			if(marks >= 35)
			{
				pass++;
			}
			else
			{
				fail++;
			}
			
			if (marks < min ) min = marks;
			
			if(marks > max)
			{
				max = marks;
				topperName = split[1];
			}
		}
		br.close();
		double avg = 0;
		if(count != 0)
		{
			avg = total / (double) count;
		}

		
		// add calculated data to report
		BufferedWriter bw = new BufferedWriter(new FileWriter("report.csv"));
		
		bw.write("Total Students: " + count + "\n");
        bw.write("Pass: " + pass + "\n");
        bw.write("Fail: " + fail + "\n");
		bw.write("Average Marks: " + String.format("%.2f", avg) + "\n");
		bw.write("Failed students marks: " + min + "\n");
		bw.write("Topper student : " + topperName + " - " + max + "\n");

		bw.close();
        
		
		// print to console
		BufferedReader br1 = new BufferedReader(new FileReader("report.csv"));
		String printline;
		
        System.out.println("--- Analytics report generated! ---\n");
        while((printline = br1.readLine()) != null)
        {
        	System.out.println(printline);
        }
        br1.close();
       
	}

}
