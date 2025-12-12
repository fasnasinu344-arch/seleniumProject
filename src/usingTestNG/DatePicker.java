package usingTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePicker {
	WebDriver driver;
	String url="https://demo.automationtesting.in/Datepicker.html";

@BeforeTest
public void browserSetup(){
	
	driver=new ChromeDriver();
	}
@BeforeMethod
public void pageUrlSetup() {
	driver.get(url);
	driver.manage().window().maximize();
}
@Test
public void pickdate() {
	driver.findElement(By.xpath("//*[@id=\"datepicker2\"]")).sendKeys("12/09/2025");
	driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/a[2]")).click();

	
}
}