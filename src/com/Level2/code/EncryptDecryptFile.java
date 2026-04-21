// Level 2 - Task 3: Encrypt and decrypt text files using basic algorithms

package com.Level2.code;

import java.io.*;
import java.util.Scanner;

public class EncryptDecryptFile {
    public static void main(String[] args) throws Exception{

        File f = new File("fileToEncryptData.txt");
        
        //Check file exists
        if (!f.exists()) {
            System.out.println("File not found!");
            return;
        }
        
        //Print original file data
        System.out.println("Original File Content:\n");
        Scanner sc = new Scanner(f);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
        
        // XOR key
        char key = 'K';
        
        FileReader fr = new FileReader(f);
        FileWriter fw = new FileWriter("encrypted.txt");
        
        int ch;
        
        System.out.println("\nEncrypted Data:");
        
        //Encrypt + PRINT ENCRYPTED DATA
        while ((ch = fr.read()) != -1) {
            char enc = (char)(ch ^ key);
            fw.write(enc);
            System.out.print(enc);
        }
        
        fr.close();
        fw.close();
        
        //Decrypt file
        FileReader fr2 = new FileReader("encrypted.txt");
        FileWriter fw2 = new FileWriter("decrypted.txt");
        
        while ((ch = fr2.read()) != -1) {
            fw2.write((char)(ch ^ key));
        }
        
        fr2.close();
        fw2.close();
        
        System.out.println("\n\nFile encrypted and decrypted successfully!");
    }
}