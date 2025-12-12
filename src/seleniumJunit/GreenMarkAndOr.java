package seleniumJunit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GreenMarkAndOr {
WebDriver driver;
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get("http://www.greenmarknatural.com");
		driver.manage().window().maximize();
	}
	@Test
	public void set() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id='menuLinkName' or @name='']/div[4]/a")).click();
		
		Thread.sleep(2000);
	}
}
