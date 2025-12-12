package seleniumJunit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathFacebook {
	WebDriver driver;
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void fdacebook() {
		//email
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/div/input")).sendKeys("fasna@gmail.com");
		//password
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[2]/div/input")).sendKeys("290dhy@");
		//login
		
	}

}
