package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LogoVisibility {
	WebDriver driver;
	String url="https://www.rediff.com";
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	@Test
	
		public void dipalyLogo() throws InterruptedException{
		Boolean logo=driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/a/img")).isDisplayed();
		if(logo) {
			System.out.println("logo is visible");
		}
		else {
			System.out.println("logo not visible");
		}
	//	Thread.sleep(2000);
		
	}

	@Test
	public void buttons() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();

		WebElement gender= driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
		Boolean femail=gender.isSelected();
		if(femail==false)
		{
			gender.click();
		}
		else {
			System.out.println("selected");
		}
		//Thread.sleep(2000);
	}
	@Test
	public void mail() throws InterruptedException {
		
		driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();

		WebElement gender=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input"));
		
		Boolean mail=gender.isSelected();
		if(mail==false)
		{
			gender.click();
		}
		else{
			System.out.println("selected");		
			}
		//Thread.sleep(20000);
		
	}
	@Test
	public void btn(){
		driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();

		Boolean btn=driver.findElement(By.xpath("//*[@id=\"Register\"]")).isEnabled();
		if(btn) {
			System.out.println("Button is enabled");
		}
		else {
			System.out.println("Button is disabled");
		}
	}
	@Test
	public void checkboxSelect() {
		driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();
		WebElement checkbox=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[15]/div/input"));
		
			Boolean check=checkbox.isSelected();
			
			if(check=false) {
				checkbox.click();
				}
			else {
				System.out.println("selected");
			}
			
	}

}

