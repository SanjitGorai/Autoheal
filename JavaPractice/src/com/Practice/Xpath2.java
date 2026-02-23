package com.Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Xpath2 {

	public static void main(String[] args) throws Exception  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Sanjit/Desktop/food.html");
		WebElement name = driver.findElement(By.id("mtr"));
		Select s=new Select(name);
		List<WebElement> allopt=s.getOptions();
		int count = allopt.size();
		System.out.println(count);
          
		
		
		for(int i=0;i<count;i++) {
			Thread.sleep(1000);
			 s.selectByIndex(i) ;		
		}
		
		for(int i=count-1;i>=0;i--) {
			Thread.sleep(1000);
			 s.deselectByIndex(i);
		}
	
		
		driver.close();
		
	}

}
