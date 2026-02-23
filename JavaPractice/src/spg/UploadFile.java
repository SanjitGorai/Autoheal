package spg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://preprod.admin.yogeshwariurban.com/");
		driver.findElement(By.id("email")).sendKeys("admin003@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Test@123");
		driver.findElement(By.id("sign-in-btn")).click();
		driver.findElement(By.linkText("WhiteList Bank")).click();
		WebElement uploadFile = driver.findElement(By.xpath("//input[@id='imageInput']"));
	//	uploadFile.click();
		uploadFile.sendKeys("C:\\Users\\Sanjit\\Desktop\\DummyPAN.jpg");
		 
		

	}

}
