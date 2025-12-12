package usingTestNG;

	import java.time.Duration;
	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.*;


	public class DatePIcker1 {
		WebDriver driver;
	    String month = "January";
	    String day = "23";
	    String year = "2026";

	    @BeforeTest
	    public void EnvSetUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(4000));
	    }

	    @BeforeMethod
	    public void UrlSetUp() {
	        driver.get("https://demo.automationtesting.in/Datepicker.html");
	    }

	    @Test
	    public void selectdate() throws InterruptedException {

	        // open calendar
	        driver.findElement(By.xpath("//img[@class='imgdp']")).click();

	        // loop until month & year match
	        while (true) {
	            String currMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
	            String currYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

	            if (currMonth.equalsIgnoreCase(month) && currYear.equalsIgnoreCase(year)) {
	                break;
	            } else {
	                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
	                Thread.sleep(500);
	            }
	        }

	        // select the date
	        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"));

	        for (WebElement dateElement : allDates) {
	            if (dateElement.getText().equals(day)) {
	                dateElement.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);
	    }

	    @AfterTest
	    public void closebrowser() {
	        driver.close();
	    }
	}


