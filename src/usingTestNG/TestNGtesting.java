package usingTestNG;
import org.testng.annotations.*;

public class TestNGtesting {
	@BeforeTest
	public void browserSetup(){
		System.out.println("Browser Details");
	}
	@BeforeMethod
	public void pageUrlSetup() {
		System.out.println("page url");
	}
	@Test
	public void TitleVerification() {
		System.out.println("page title verification");
	}
	@Test
	public void CurrentUrl() {
		System.out.println("url verification");
	}
	@Test
	public void pageSource() {
		System.out.println("Text contains");
	}
	@AfterMethod
	public void tabclose() {
		System.out.println("tab closed");
	}
	@AfterTest
	public void browserclose() {
		System.out.println("Browser closing....");
	}
}
