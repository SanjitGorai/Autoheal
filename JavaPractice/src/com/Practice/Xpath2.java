package com.Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath2 {

	public static void main(String[] args) throws Exception  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		List<WebElement> name = driver.findElements(By.xpath("//a"));
		int count = name.size();
		System.out.println(count);

		for(int i=0;i<count;i++) {
			String text1 = name.get(i).getText();
			System.out.println(text1);    		
		}
		
		name.get(count-2).click();
		
		//driver.close();
		
	}

}
