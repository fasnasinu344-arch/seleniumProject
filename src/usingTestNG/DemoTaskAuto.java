package usingTestNG;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoTaskAuto {
	WebDriver driver;
	String url="https://demo.automationtesting.in/Register.html";
	
	@BeforeTest
	public void browserSetup(){
		
		driver=new EdgeDriver();
		}
	@BeforeMethod
	public void pageUrlSetup() {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //implicit wait
	}
	
	@Test
	public void mouseOver() {
		WebElement switchTo=driver.findElement(By.xpath("//a[normalize-space()='SwitchTo']"));
		Actions act = new Actions(driver);
		act.moveToElement(switchTo).perform();
		driver.findElement(By.xpath("//a[normalize-space()='Alerts']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
		Alert a=driver.switchTo().alert();
		String expectation="I am an alert box!";
		String actual=a.getText();
		if(expectation.equals(actual)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		a.accept();
		
		
		driver.findElement(By.xpath("//a[normalize-space()='Alert with OK & Cancel']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		Alert b=driver.switchTo().alert();
		String expect2="Press a Button !";
		String actual2=a.getText();
		if(expectation.equals(actual2)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		a.accept();
		
		
		driver.findElement(By.xpath("//a[normalize-space()='Alert with Textbox']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		Alert C=driver.switchTo().alert();
		String expect3="Please enter your name";
		
		String actual3=a.getText();
		if(expectation.equals(actual3)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		a.accept();
	}
	@Test
	public void mouseOver6() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));  //explicit wait
		
		WebElement Widget = driver.findElement(By.xpath("//a[normalize-space()='Widgets']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(Widget).perform();
		driver.findElement(By.xpath("//a[normalize-space()='Accordion']")).click();
		

	
}
	
	@Test
	public void mouseOver5() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));  //explicit wait
		
		driver.findElement(By.xpath("//a[normalize-space()='WebTable']")).click();
		
		WebElement Video = driver.findElement(By.xpath("//a[normalize-space()='Video']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(Video).perform();
		driver.findElement(By.xpath("//a[normalize-space()='Youtube']")).click();

	
}
	}
	
	