package usingTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Hdfcbank {
	WebDriver driver;
	String url="https://netbanking.hdfcbank.com/netbanking/";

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
public void bank() {
	WebElement frame1=driver.findElement(By.xpath("/html/frameset/frameset/frame"));
	driver.switchTo().frame(frame1);
	driver.findElement(By.name("fldLogingUserId")).sendKeys("123");
	
	
	driver.findElement(By.xpath("//*[@id=\"pageBody\"]/div[1]/form/div[3]/div/div/div[2]/div[2]/div[2]/div[2]/a")).click();
}
}
