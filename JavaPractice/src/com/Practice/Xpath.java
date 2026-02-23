package com.Practice;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
			

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
	     
		String originalTitle="Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com";
		String title = driver.getTitle();
	//	System.out.println(title);
		if(title.equals(originalTitle)) {
			System.out.println("Test is pass");
		}else {
			System.out.println("Test is Fail");
		}
			
			driver.close();	    
			
	}

}
