package spg;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Windows.html");
		String parentwin = driver.getWindowHandle();
		driver.findElement(By.xpath("//a[normalize-space()='Open Seperate Multiple Windows']")).click();
		driver.findElement(By.xpath("//button[@onclick='multiwindow()']")).click();
		Set<String> wh = driver.getWindowHandles();
		ArrayList<String>ar=new ArrayList<String>(wh);
		int count = ar.size();
		System.out.println(count);
		driver.switchTo().window(ar.get(1));
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.switchTo().window(ar.get(0));
		driver.findElement(By.xpath("//button[@onclick='multiwindow()']")).click();
		System.out.println(driver.getTitle());
	//	driver.switchTo().window(ar.get(0));
		driver.switchTo().window(ar.get(2));
		System.out.println(driver.getTitle());
		driver.quit();
		
	}

}
