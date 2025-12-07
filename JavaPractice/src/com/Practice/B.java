package com.Practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class B {
	
	

	public static void main(String[] args)   {
		
		try {
			FileInputStream f= new FileInputStream("C:\\Users\\Sanjit\\Desktop\\revathy");
			System.out.println("File Found");
			
		} catch (FileNotFoundException e) {
			
			System.out.println("File not found");
		}
		
		
	}

}
