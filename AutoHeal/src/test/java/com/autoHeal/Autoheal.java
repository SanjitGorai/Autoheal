package com.autoHeal;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.autoheal.AutoHealLocator;

import util.AutoHealManager;



public class Autoheal {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		AutoHealLocator autoHeal = AutoHealManager.createMinimalAutoHeal(driver);
		// AutoHeal auto-detects locator type and heals if needed
		driver.get("https://dashboard.qa.urjafin.com/");
		autoHeal.findElement("//inpu[@id='emai']", "Enter your mail").sendKeys("sanjith@admin.com");
		autoHeal.findElement("//[@id='pass']", "Enter your Password").sendKeys("Admin@123");
		autoHeal.findElement("//inp[@id='sign-in-btn']", "Sign in").click();
		Thread.sleep(10000);
		autoHeal.findElement("//span[@class='navigation-text']", "Customer Statements").click();
		
		Thread.sleep(5000);
		driver.quit();
		autoHeal.shutdown();
	}

}
