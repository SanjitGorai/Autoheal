package com.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AA {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Amar@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("Amar@123");
		driver.findElement(By.xpath("//button")).click();

		
		
		
	}

}
