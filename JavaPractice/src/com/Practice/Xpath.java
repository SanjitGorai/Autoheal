package com.Practice;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
			

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/Sanjit/Desktop/food.html");
		
		HashSet<String>hs=new HashSet<String>();
		WebElement mtrListbox = driver.findElement(By.xpath("//select[@id='mtr']"));	
		Select s=new Select(mtrListbox);
		
		  List<WebElement> allOption = s.getOptions();
		  int count = allOption.size();
		  
		  for(int i=0;i<count;i++) {
			  Thread.sleep(1000);
			 
			String text = allOption.get(i).getText();
			System.out.println(hs.add(text));
			if(hs.add(text)) {
				
				System.out.println(text);
			}
			 
		  }
			
			driver.close();	    
			
	}

}
