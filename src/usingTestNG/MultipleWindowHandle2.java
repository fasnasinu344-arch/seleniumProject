package usingTestNG;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleWindowHandle2 {
	WebDriver driver;
	String url="https://demo.guru99.com/popup.php";

@BeforeTest
public void browserSetup(){
	
	driver=new ChromeDriver();
	}
@BeforeMethod
public void pageUrlSetup() {
	driver.get(url);
	driver.manage().window().maximize();
}

@Test
public void HandleWindow() {
	String parentWindow=driver.getWindowHandle();
	System.out.println("paret window="+driver.getTitle());
	driver.findElement(By.xpath("/html/body/p/a")).click();
	Set<String>allWindowHndles=driver.getWindowHandles();
	for(String handle:allWindowHndles) {
		if(!handle.equalsIgnoreCase(parentWindow)) {
			driver.switchTo().window(handle);
			driver.findElement(By.name("emailid")).sendKeys("fasna@gmail.com");
			driver.findElement(By.name("btnLogin")).click();
			driver.close();
		}
		driver.switchTo().window(parentWindow);
	}
	
	
}
}