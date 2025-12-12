package seleniumJunit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {
WebDriver driver;
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void fdacebook() {
		//email
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("fasna@gmail.com");
		//password
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("23@gh");
		//login
		driver.findElement(By.xpath("//button[@name='login']")).click();
		
}
}