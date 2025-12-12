package usingTestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GroupingFeature {
	@BeforeTest
	public void browserSetup(){
		System.out.println("Browser Details");
	}
	@BeforeMethod
	public void pageUrlSetup() {
		System.out.println("page url");
	}
	@Test(groups= {"sanity","smoke"})
	public void TitleVerification() {
		System.out.println("page title verification");
	}
	@Test(groups="sanity")
	public void CurrentUrl() {
		System.out.println("url verification");
	}
	@Test(groups={"smoke","regression"})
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
