package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
WebDriver driver;
	
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get("https://www.Amazon.in");
		driver.manage().window().maximize();
	}
	@Test
	public void parentnode() throws InterruptedException{
		driver.findElement(By.xpath("//*[@id='nav.xshop']/ul/li[10]/div/a")).click();
		
	
		
		driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[5]/div/a")).click();
		
		Thread.sleep(2000);

		
	}
//	@After
//	public void browsclose() {

	//}

}
