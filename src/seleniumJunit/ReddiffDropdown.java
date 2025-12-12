package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ReddiffDropdown {
		WebDriver driver;
			
			@Before
			public void Demo(){
				driver=new ChromeDriver();
				driver.get("https://www.rediff.com/");
				driver.manage().window().maximize();
			}
			@Test
			public void titleVerification() {
				String actualresult=driver.getTitle();
				String expectedResult="Rediffmail";
				System.out.println("Title="+ actualresult);
				if(actualresult.equals(expectedResult)) {
					System.out.println("pass");
				}
				else {
					System.out.println("Fail");
				}
			}
			
			@Test
			
				public void RediffDropdown() throws InterruptedException{
					driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();
					
					WebElement day=(driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[8]/select")));
					Select d=new Select(day);
					d.selectByIndex(04);
					
					Select month=new Select(driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]")));
					month.selectByIndex(07);
					Thread.sleep(1000);
					Select year=new Select(driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]")));
					year.selectByValue("2010");
					
					Select country=new Select(driver.findElement(By.xpath("//*[@id=\"country\"]")));
					country.selectByIndex(3);
					
					Select city=new Select(driver.findElement(By.xpath("//*[@id=\"div_city\"]/div/select")));
					city.selectByVisibleText("Cochin");
					}
			@After
			public void browserclose() {
				driver.close();
			}
}

