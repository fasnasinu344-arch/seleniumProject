package usingTestNG;

	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	public class ScrollDownVerification {
		WebDriver driver;
		@BeforeTest
		public void urlsetup() {
			driver=new ChromeDriver();
			driver.get("http://www.greenmarknatural.com/");
			driver.manage().window().maximize();

			
		}
		@Test
		public void scrolldown() throws InterruptedException {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0, 250);");
		    Thread.sleep(3000);
		}
		@Test
		public void element() throws InterruptedException {
			WebElement Element=driver.findElement(By.xpath("//*[@id=\"contentBlock932185270\"]/div/div/div/div/div[2]/div[2]/div/div/div[5]/div/div/div"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView();", Element);
			Thread.sleep(3000);
			
		}
		@Test
		public void buttom() throws InterruptedException {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, document.body.scrollHeight);");
			Thread.sleep(3000);

		}
		@Test
		public void text() throws InterruptedException {
			WebElement ele=driver.findElement(By.xpath("//*[@id=\"contentBlock932185268\"]/div/div/div/div/div[2]/div[1]/div"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView();", ele);
			Thread.sleep(3000);
		}
}
