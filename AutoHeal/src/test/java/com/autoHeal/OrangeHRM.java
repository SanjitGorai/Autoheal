package com.autoHeal;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.autoheal.AutoHealLocator;

import util.AutoHealManager;

public class OrangeHRM {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		AutoHealLocator autoHeal = AutoHealManager.createMinimalAutoHeal(driver);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		autoHeal.findElement("//inpu[@na='username']", "Enter username inside username field").sendKeys("Admin");

	}

}
