package spg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerFromCalender {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/date-picker");
		driver.findElement(By.xpath("(//div[@class='react-datepicker__input-container'])[1]")).click();
		driver.findElement(By.xpath("//div[text()='11']")).click();
		
	}

}
