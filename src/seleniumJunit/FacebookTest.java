package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTest {
	WebDriver driver;
	@Before
	public void envSetup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
	}
	@Test
	public void loginValidation() throws InterruptedException{
		//email
		driver.findElement(By.name("email")).sendKeys("abc123@gmail.com");
		Thread.sleep(1000);
		//password
		driver.findElement(By.id("pass")).sendKeys("12As2@3");
		Thread.sleep(1000);
		//button
		driver.findElement(By.name("login")).click();
		
	}
	@After
	public void browserClose() {
		driver.close();
	}

}
