package spg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Windows.html");
		String parentWin = driver.getWindowHandle();
		driver.findElement(By.xpath("(//button[@class='btn btn-info'])[1]")).click();
		Set<String> allWind = driver.getWindowHandles();
	//	System.out.println(allWind);
		for(String win:allWind) {
			if(!parentWin.equals(win)) {
			driver.switchTo().window(win);
		     System.out.println(driver.getTitle());
			}
		}
		driver.switchTo().window(parentWin);
		driver.findElement(By.linkText("Home")).click();
		 System.out.println(driver.getTitle());
        driver.quit();
	}

}
