package usingTestNG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class AssertionHard {
	WebDriver driver;


	@BeforeTest
	public void browserStp() {
		driver=new ChromeDriver();
		
	}

	@BeforeMethod
	public void urlstp() {
		driver.get("https://www.google.com");
		driver.manage().window().maximize();

	}
	@Test
	public void test() {
		String expectation ="google";
		String actual=driver.getTitle();
		System.out.println("Actual result="+actual);
		Assert.assertEquals(actual, "google");
		
	}

}
