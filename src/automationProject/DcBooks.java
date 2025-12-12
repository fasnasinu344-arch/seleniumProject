package automationProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DcBooks {
	WebDriver driver;
	String url="https://dcbookstore.com/";
	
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
	@Test (priority=-1)
	public void TitleVerification() {
		String actualresult=driver.getTitle();
		String expectedResult="";
		System.out.println("Title="+ actualresult);
		if(actualresult.equals(expectedResult)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		
	}
	
	@Test
	public void CurrentUrl() {
		String actualresult=driver.getCurrentUrl();
		System.out.println("URL  " +actualresult);
	}
	
	@Test
	public void pageSource() {
		String src=driver.getPageSource();
		
		if(src.contains("NEW RELEASES") )
				{
			System.out.println("pass=Text contains");
			
		}
		else {
			System.out.println("fail=Text not contains");
		}
	}
}
