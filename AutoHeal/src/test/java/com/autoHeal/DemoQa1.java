package com.autoHeal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.autoheal.AutoHealLocator;

import util.AutoHealManager;

public class DemoQa1 {

	public static void main(String[] args) throws Exception {
			
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		AutoHealLocator autoHeal = AutoHealManager.createMinimalAutoHeal(driver);
		driver.get("https://demoqa.com/");
		autoHeal.findElement("//div[@class='card-body']","Click on Element").click();
	//	autoHeal.findElement("//div[@class='header-text']", "Click on elements left side").click();
		autoHeal.findElement("//span[text()='Text Boxt']", "Click on textbox left side").click();
		autoHeal.findElement("//input[@id='userName']", "Enter the full Name ").sendKeys("Sanjit@gmail.com");
		
		autoHeal.findElement("//input[@id='userName']", "Clear the full Name in same input field").clear();
		driver.quit();
		autoHeal.shutdown();
	}

}
