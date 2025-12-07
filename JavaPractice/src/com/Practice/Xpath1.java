package com.Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Xpath1 {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.vtiger.com/");
		
		WebElement company = driver.findElement(By.id("companyDropdown"));	//	driver.close();
		Actions a=new Actions(driver);
		a.moveToElement(company).perform();
		driver.findElement(By.linkText("Contact Us")).click();
		String phon = driver.findElement(By.xpath("//p[contains(text(),'Bengaluru')]/../p[2]")).getText();
		 
		System.out.println(phon);
		driver.close();
			}

}
