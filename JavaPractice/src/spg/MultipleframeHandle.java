package spg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleframeHandle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Frames.html");
	//	driver.findElement(By.xpath("(//a[@class='analystic'])[2]")).click();
	    WebElement parentFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
        WebElement childFrame = driver.findElement(By.cssSelector("#singleframe"));
    //    driver.switchTo().frame(parentFrame);
        driver.switchTo().frame(childFrame);
       driver.findElement(By.xpath("//input[@xpath='1']")).sendKeys("Sanjit");
      
	}

}
