package usingTestNG;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting {
	WebDriver driver;
	@BeforeTest
	@Parameters("browser")
	public void browserSetUp(String browser){
		if(browser.equalsIgnoreCase("Chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")){
			driver=new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
	}
	@BeforeMethod
	public void urlsetup() {
		driver.get("http://www.google.com");
	}
	@Test
	public void TitleVerification() {
		String actualResult=driver.getTitle();
		if(actualResult.equalsIgnoreCase("google")) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	@AfterTest
	public void browserClose(){
		driver.quit();
	}
	

}
