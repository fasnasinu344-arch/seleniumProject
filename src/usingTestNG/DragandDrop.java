package usingTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDrop {
	WebDriver driver;
	String url="https://demoqa.com/droppable";
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
		@BeforeMethod
		public void urlsetup()
		{
			driver.get(url);
			driver.manage().window().maximize();
		}
	
	@Test
	public void droppable() throws InterruptedException {
		WebElement drag=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement drop=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		Actions act=new Actions(driver);
		
			String actual=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p")).getText();
			System.out.println(actual);
			Thread.sleep(3000);
	//		act.dragAndDrop (drag, drop).perform();
			act.clickAndHold(drag).moveToElement(drop).release().build().perform();
			String expt="Dropped";
			if(expt.equalsIgnoreCase(actual)) {
				System.out.println("pass");
			}
			else
			{
				System.out.println("FAIL");
			}
		}

	}

