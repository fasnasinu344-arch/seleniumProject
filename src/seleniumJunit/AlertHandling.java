package seleniumJunit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertHandling {
	WebDriver driver;
	String url="file:///C:/Users/Dell/Desktop/alert.html";
	@Before
	public void EnvSetup(){
		driver=new ChromeDriver();
		driver.get("url");
	}
	@Test
	public void HandlingAlert() throws InterruptedException {
		
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=driver.switchTo().alert();
		String expectation="Hello! Iam an alert box";
		String actual=a.getText();
		if(expectation.equals(actual)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		a.accept();
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("fasna");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("sinu");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/input[4]")).click();
	}
}