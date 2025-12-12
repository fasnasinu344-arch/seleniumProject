package usingTestNG;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleWindowHandling {
	WebDriver driver;
	String url="https://www.google.com";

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
public void HandleWindow() throws InterruptedException  {
	String ParentWindow=driver.getWindowHandle();
	System.out.println("Title of google:"+driver.getTitle());
	
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.facebook.com/");
	
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.ebay.com/");
	System.out.println(driver.getTitle());
	
	ArrayList<String> Windowdetails=new ArrayList<>(driver.getWindowHandles());
	driver.switchTo().window(Windowdetails.get(1));
	System.out.println(driver.getTitle());

}
}