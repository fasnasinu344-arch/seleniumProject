package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class green {
WebDriver driver;
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get("http://www.greenmarknatural.com");
		driver.manage().window().maximize();
	}
	@Test
	public void set() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//*[@id=\"menuLinkName\"]/div[2]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"crt-btn-onscroll\"]")).click();
	}
	@After
	public void  browserclose() {
		driver.close();
	}
}
