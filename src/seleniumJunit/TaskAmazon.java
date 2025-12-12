package seleniumJunit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.junit.Test;
public class TaskAmazon {
WebDriver driver;
	
	@Before
	public void EnvSetup(){
		driver=new EdgeDriver();
		driver.get("http://www.Amazon.in");
		
	}

	@Test
	
		public void Search() throws InterruptedException {
			
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile",Keys.ENTER);
		driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
		driver.findElement(By.id("ap_email_login")).sendKeys("fasna23@.com");
		Thread.sleep(2000);
		driver.findElement(By.id("continue")).click();
		driver.navigate().back();
		driver.navigate().back();
		driver.navigate().back();
		driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[6]/div/a")).click();

		driver.findElement(By.xpath("//*[@id='nav-tools']/a[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"nav-hamburger-menu\"]/i")).click();

		
		driver.findElement(By.xpath("//*[@id=\"hmenu-content\"]/div[1]/section[3]/ul/li[1]/a/div")).click();
		
		
		driver.findElement(By.xpath("//*[@id=\"hmenu-content\"]/div[8]/section/ul/li[1]/a")).click();
		
	}
	

}
