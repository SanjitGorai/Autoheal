package com.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindheightAndWidth {

	public static void main(String[] args) {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com/");
			WebElement passfield = driver.findElement(By.id("pass"));
			int width = passfield.getSize().getWidth();
			int height = passfield.getSize().getHeight();
			System.out.println(width);
			System.out.println(height);
	}

}
