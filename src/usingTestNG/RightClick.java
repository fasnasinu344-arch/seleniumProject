package usingTestNG;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightClick {
	WebDriver driver;
	String url="https://demo.guru99.com/test/simple_context_menu.html";
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlsetup()
	{
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //implicit wait
	}
  @Test
  public void RightClickHand() throws InterruptedException {
	
	  Actions act=new Actions(driver);

	  WebElement rightClickBtn= driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
	  act.contextClick(rightClickBtn).perform();
	  driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
	  Alert alertedit=driver.switchTo().alert();
	  alertedit.accept();
	  
	  Thread.sleep(1000);
	
	  WebElement rightclick1=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[2]"));
	  act.contextClick(rightclick1).perform();
	  
	  
	  
  }
	@Test
	public void DoubleClickHand() {
		Actions act=new Actions(driver);
		WebElement doubleClickBtn = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(doubleClickBtn).perform();
		Alert alert=driver.switchTo().alert();
		String exp="you double clicked me.Thank you";
		String actual=alert.getText();
		System.out.println(actual);
		if(exp.equalsIgnoreCase(actual)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("fail");

		}
		alert.accept();
	}
	
}
