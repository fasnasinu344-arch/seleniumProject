package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleBooks {
	WebDriver driver;
	@Before
	public void envSetup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
	}
	@Test
	public void searchbooks(){
		
		driver.findElement(By.id("input")).sendKeys("books");
	
	}
	@After
	public void browserClose() {
		driver.close();
	}
}
