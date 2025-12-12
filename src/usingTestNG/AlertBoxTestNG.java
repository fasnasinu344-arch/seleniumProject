package usingTestNG;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AlertBoxTestNG {
	WebDriver driver;
	String url="file:///C:/Users/Dell/Desktop/alert.html";
	
	@BeforeTest
	public void browserSetup(){
		
		driver=new ChromeDriver();
		}
	@BeforeMethod
	public void pageUrlSetup() {
		driver.get(url);
		driver.manage().window().maximize();

}
	@Test(priority=1,invocationCount=2)  //invocation count feature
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
