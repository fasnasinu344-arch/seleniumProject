package usingTestNG;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GoogleTestNG {
	WebDriver driver;
	String url="http://www.google.com";
	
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
	public void TitleVerification() {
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
	public void CurrentUrl() {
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
	@Test
	public void brokenLink() throws IOException {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Link count="+links.size());
		for(int i=0;i<links.size();i++) {
			WebElement e=links.get(i);
			String u=e.getAttribute("href");
			verify(u);
			
		}
	}
		public void verify (String u) throws IOException{
			try {
				URL ul=new URL(u);
				HttpURLConnection con=(HttpURLConnection) ul.openConnection();
				con.setConnectTimeout(3000);
				con.connect();
				if(con.getResponseCode()==200) {
					System.out.println("Valid  -->"+u);
					
					}
				else {
					System.out.println("Invalid -->");
				}
			}
			catch(MalformedURLException e) {
				e.printStackTrace();
			}
		
}
		@Test
		public void dipalyLogo() throws InterruptedException{
			Boolean logo=driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/svg")).isDisplayed();
			if(logo) {
				System.out.println("logo is visible");
			}
			else {
				System.out.println("logo not visible");
			}
		}
		
		@Test
		public void pageScreenshot() throws IOException {
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src, new File("D:\\Automation\\SCREENSHORT//Google.png"));
		}
		@Test
		public void ElementScreenShot() throws IOException {
			WebElement ele=driver.findElement(By.name("q"));
			File src=ele.getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src,new File("D:\\Automation\\SCREENSHORT//googlesearch.png"));
		}
		@Test
		public void buttonVerification()
		{
			String val=driver.findElement(By.name("q")).getAttribute("value");
			System.out.println(val);
		}
		@Test
		public void DisplayText()
		{
			String val=driver.findElement(By.name("btnk")).getAttribute("value");
			System.out.println(val);
		}
		@Test
		public void KeysEnterandLocatorName() {
			driver.findElement(By.name("q")).sendKeys("Books",Keys.ENTER);
		}
		@Test
		public void locatorid() throws InterruptedException{
			driver.findElement(By.id("APjFqb")).sendKeys("Cars",Keys.ENTER);
			Thread.sleep(2000);
			
		}

//	@AfterTest
	//public void browserClose(){
		//driver.quit();
		//}
}


	
