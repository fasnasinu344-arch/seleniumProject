package usingTestNG;


import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TaskDemoAutomation {
	WebDriver driver;
	String url="https://demo.automationtesting.in/Register.html";
	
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
		String expectedResult="Register";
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
		
		if(src.contains("Automation Demo Site")) {
			System.out.println("pass=Text contains");
			
		}
		else {
			System.out.println("fail=Text not contains");
		}
	}
	
	
	@Test(priority=2)
	public void LogoVisibility() throws InterruptedException{
		Boolean logo=driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[1]/a/img")).isDisplayed();
		if(logo) {
			System.out.println("logo is visible");
		}
		else {
			System.out.println("logo not visible");
		}
	}
	
	//broken link
	@Test(enabled=false)  //priority enabled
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
		
		//scroll down
		@Test(priority=-2)
		public void scrolldown() throws InterruptedException {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0, 250);");
		    Thread.sleep(3000);
		}
		
		//scroll to the bottom of the page
		@Test(priority=3)
		public void bottom() throws InterruptedException {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, document.body.scrollHeight);");
			Thread.sleep(3000);
		}
		
		
		@Test(priority=4)
		public void mouseOver() {
			
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));  //explicit wait
			
			WebElement Video = driver.findElement(By.xpath("//a[normalize-space()='Video']"));
			
			Actions act = new Actions(driver);
			
			act.moveToElement(Video).perform();
			
			driver.findElement(By.xpath("//a[normalize-space()='Youtube']")).click();

	}
		
		@Test
		public void firstname() throws InterruptedException {
			driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Izin");
			
			driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Muhammed");
			
			driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea")).sendKeys("KULAKKATTIL");
			
			driver.findElement(By.xpath("//*[@id=\"eid\"]/input")).sendKeys("izin123@gmail.com");
			
			driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("8567345278");
			
			Thread.sleep(1000);
		}
		@Test
		public void radioButton() throws InterruptedException {
			
		
			WebElement gender= driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input"));
			Boolean mail=gender.isSelected();
			if(mail==false)
			{
				gender.click();
			}
			else {
				System.out.println("selected");
			}
	
	
			WebElement checkbox=driver.findElement(By.xpath("//input[@id='checkbox1']"));
			
			Boolean check=checkbox.isSelected();
			
			if(check=false) {
				checkbox.click();
				}
			else {
				System.out.println("selected");
			}
			
			Thread.sleep(1000);
		}
		@Test(priority=10)
		public void language() throws InterruptedException {
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
			
			Select skill=new Select(driver.findElement(By.xpath("//select[@id='Skills']")));
			skill.selectByValue("Analytics");
			
			Thread.sleep(1000);
			
			WebElement day=(driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[8]/select")));
			Select d=new Select(day);
			d.selectByIndex(04);
			
			Select month=new Select(driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]")));
			month.selectByIndex(07);
			
			Select year=new Select(driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]")));
			year.selectByValue("2010");
			
			Thread.sleep(1500);
			
			driver.findElement(By.xpath("//input[@id='firstpassword']")).sendKeys("123@Izin");
			
			driver.findElement(By.xpath("//input[@id='secondpassword']")).sendKeys("123@Izin");
			  
			Thread.sleep(1000);
			
			
			WebElement SubmitBtn=driver.findElement(By.xpath("//button[@id='submitbtn']"));
			Boolean Submit=SubmitBtn.isEnabled();
			if(Submit) {
				System.out.println("Submit Button is enabled");
				if(Submit==true) {
					SubmitBtn.click();
				}
			}
			else {
				System.out.println("Submit Button is disabled");
			}
			
			
			Boolean RefreshBtn=driver.findElement(By.xpath("//button[@id='Button1']")).isEnabled();
			if(RefreshBtn) {
				System.out.println("Refresh Button is enabled");
			}
			else {
				System.out.println("Refresh Button is disabled");
			}
			Thread.sleep(1000);	
		}
		@Test
		public void mouseOver2() throws InterruptedException {
			WebElement switchTo=driver.findElement(By.xpath("//a[normalize-space()='SwitchTo']"));
			Actions act = new Actions(driver);
			act.moveToElement(switchTo).perform();
			driver.findElement(By.xpath("//a[normalize-space()='Alerts']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
			Alert a=driver.switchTo().alert();
			String expectation="I am an alert box!";
			String actual=a.getText();
			if(expectation.equals(actual)) {
				System.out.println("pass");
			}
			else {
				System.out.println("Fail");
			}
			a.accept();
			
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//a[normalize-space()='Alert with OK & Cancel']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
			Alert b=driver.switchTo().alert();
			String expect2="Press a Button !";
			String actual2=a.getText();
			if(expectation.equals(actual2)) {
				System.out.println("pass");
			}
			else {
				System.out.println("Fail");
			}
			a.accept();
			
			
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//a[normalize-space()='Alert with Textbox']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
			Alert C=driver.switchTo().alert();
			String expect3="Please enter your name";
			
			String actual3=a.getText();
			if(expectation.equals(actual3)) {
				System.out.println("pass");
			}
			else {
				System.out.println("Fail");
			}
			a.accept();
			
			Thread.sleep(1000);
		}
		@Test
		public void mouseOver6() {
			
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));  //explicit wait
			
			WebElement Widget = driver.findElement(By.xpath("//a[normalize-space()='Widgets']"));
			
			Actions act = new Actions(driver);
			act.moveToElement(Widget).perform();
			driver.findElement(By.xpath("//a[normalize-space()='Accordion']")).click();
			

	
	}
		
		
		
}
		


		

	
		



