package seleniumJunit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot {
	WebDriver driver;
	String url=("https://www.google.com/");
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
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
}
