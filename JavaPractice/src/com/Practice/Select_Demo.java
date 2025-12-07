package com.Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Select_Demo {

	public static void main(String[] args) throws Exception {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("file:///C:/Users/Sanjit/Desktop/food.html");
			
			WebElement mtrListbox = driver.findElement(By.id("mtr"));
			Select s = new Select(mtrListbox);
			
			
			driver.close();
			
			
	}

}
