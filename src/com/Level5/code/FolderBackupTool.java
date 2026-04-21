//Level 5 - Task 2: Automated folder backup tool

package com.Level5.code;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FolderBackupTool {

	public static void main(String[] args) throws Exception{
		String sourcePath = "C:\\Users\\Dell\\Documents\\My Web Sites\\WebSite1";

		String time = new SimpleDateFormat("EEE dd MMM yyyy HH-mm-ss").format(new Date());
		String backupPath = "C:\\Users\\Dell\\Desktop\\Project_Copied files Destination - "+ time;
        
		File source = new File(sourcePath);
		File backup = new File(backupPath);
		if(!source.exists() || !source.isDirectory())
		{
		    System.out.println("Source folder not found!");
		    return;
		}
		
		// create backup folder
		if(!backup.exists())
		{
			backup.mkdirs();        
		}

		
		for(File file : source.listFiles())
		{
			File destFile = new File(backup, file.getName());
			if(!destFile.exists())
			{
				copyFile(file, destFile);
				System.out.println("Copied: " + file.getName());
			}
		}
		System.out.println("Backup created successfully at : " + backupPath);
	}
	
	//here coping only new file coming
    static void copyFile(File src, File dest) throws Exception
    {

        FileInputStream fis = new FileInputStream(src);
        FileOutputStream fos = new FileOutputStream(dest);

        byte[] buffer = new byte[1024];
        int len;

        while ((len = fis.read(buffer)) > 0)
        {
            fos.write(buffer, 0, len);
        }

        fis.close();
        fos.close();
    }
}