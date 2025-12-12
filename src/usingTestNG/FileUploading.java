package usingTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploading {
	
	
	WebDriver driver;
	String url="https://demo.guru99.com/test/upload/";

@BeforeTest
public void browserSetup(){
	
	driver=new ChromeDriver();
	}
@BeforeMethod
public void pageUrlSetup() {
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //implicit wait


}
@Test
public void uploading() {
	WebElement upload=driver.findElement(By.xpath("//input[@id='uploadfile_0']"));
	upload.sendKeys("\"C:\\Users\\Dell\\Downloads\\XYZ bank_merged.pdf\"");
	WebElement checkbox=driver.findElement(By.xpath("//input[@id='terms']"));
	checkbox.click();
	WebElement submitfile=driver.findElement(By.xpath("//button[@id='submitbutton']"));
	submitfile.click();
		
}
}