package usingTestNG;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionReddiff {
	WebDriver driver;
	String url="https://www.rediff.com/";
	
	@BeforeTest
	public void Demo(){
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();

	}
	//@BeforeMethod
	//public void setup() {
	//	driver.get("url");
	//	driver.manage().window().maximize();
	//}
	@Test
	public void rediff() throws InterruptedException {
		
		driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();
		
		Thread.sleep(2000);
		WebElement fullname=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		fullname.sendKeys("fasna");
	
		WebElement email=driver.findElement(By.xpath("//input[@id='login21c263d0']"));
		
		Actions act=new Actions(driver);
		
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		
		
		act.keyDown(email,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		
		
		act.build().perform();
	}
	
}
