package com.Practice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchronisation {

	public static void main(String[] args) {
			
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		 //WebElement ele = driver.findElement(By.name("username"));
		
		WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		ele.sendKeys("Admin");
		
		WebElement ele1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		ele1.sendKeys("admin123");
		
		WebElement ele2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button")));
		ele2.click();
		
	
		
		
	}

}
