package com.autoHeal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.autoheal.AutoHealLocator;

import util.AutoHealManager;



public class Autoheal2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		AutoHealLocator autoHeal = AutoHealManager.createMinimalAutoHeal(driver);
		// AutoHeal auto-detects locator type and heals if needed
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		autoHeal.findElement("//inpu[@name='username']", "Enter Username").sendKeys("Admin");
		autoHeal.findElement("//inpu[@name='password']", "Enter Password").sendKeys("admin123");
		autoHeal.findElement("//butto[@type='submit']", "Click on Login").click();
		autoHeal.findElement("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']", "Click on Admin").click();
		Thread.sleep(5000);
		autoHeal.findElement("//button[@type='button']", "Click On + Add Button").click();
		Thread.sleep(3000);
		autoHeal.findElement("//div[@class='oxd-select-wrapper']", "Click on User Role on Select Dropdown").click();
		autoHeal.findElement("//div[@class='oxd-select-option']", "Select Admin").click();
		Thread.sleep(5000);
		autoHeal.findElement("//input[@placeholder='Type for hints...']", "Enter Employee Name").sendKeys("James Butler");
		Thread.sleep(5000);
		autoHeal.findElement("//div[@class='oxd-select-text oxd-select-text--focus']", "Click on status on select dropdown").click();
		autoHeal.findElement("//div[@class='oxd-select-option']", "Select Enabled").click();
		autoHeal.findElement("//input[@class='oxd-input oxd-input--focus oxd-input--error']", "Enter Username").sendKeys("Butler");
		
		autoHeal.findElement("//input[@type='password']", "Enter Password on Password field").sendKeys("Butler@123");
		Thread.sleep(3000);
		autoHeal.findElement("//input[@type='password']", "Enter confirm Password on confirm Password field").sendKeys("Butler@123");
		autoHeal.findElement("//button[@type='button']", "Click On Cancel Button").click();
		Thread.sleep(10000);
		driver.quit();
		autoHeal.shutdown();
	}

}
