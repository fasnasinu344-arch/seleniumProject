package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class GoogleTest {
	WebDriver driver;
	@Before
	public void envSetup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
	}
	@Test
	public void titleVerification() {
		String actualresult=driver.getTitle();
		String expectedResult="Google";
		System.out.println("Title="+ actualresult);
		if(actualresult.equals(expectedResult)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	@Test
	public void currentUrl() {
		String actualresult=driver.getCurrentUrl();
		System.out.println("URL  " +actualresult);
	}
	@Test
	public void pageSource() {
		String src=driver.getPageSource();
		
		if(src.contains("Google Search")) {
			System.out.println("pass=Text contains");
			
		}
		else {
			System.out.println("fail=Text not contains");
		}
	}
	@After
	public void browserclose() {
		driver.close();
		//driver.quit();
	}
}
