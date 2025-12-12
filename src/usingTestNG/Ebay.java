package usingTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebay {
	WebDriver driver;
	String url="https://www.ebay.com/";
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
		@BeforeMethod
		public void urlsetup()
		{
			driver.get(url);
			driver.manage().window().maximize();
		}

	

	@Test
	public void mouseOver() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));  //explicit wait
		
		WebElement Electronics = driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/a"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(Electronics).perform();
		
		driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[2]/ul/li[3]/a")).click();

}
}