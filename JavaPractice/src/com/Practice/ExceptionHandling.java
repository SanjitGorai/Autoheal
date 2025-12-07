package com.Practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ExceptionHandling {

	
	public static void main(String[] args) throws IOException {
		
			
			FileOutputStream f1=new FileOutputStream("C:\\Users\\Sanjit\\Desktop\\spg1");
			Properties p=new Properties();
			
			    p.setProperty("Sanjit", "kjcnkjsncksn");
		        p.setProperty("Saran", "sdcbksdcnnksdcn");
		        p.store(f1,"");
			
			
		
			System.out.println("file find it");
		
	}
	
		
	

}
