package usingTestNG;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatadrivenXls {
	WebDriver driver;
	String url="https://www.facebook.com/";
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlsetup()
	{
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //implicit wait

	}
	@Test
	public void facebookxls() throws IOException, InterruptedException {
		FileInputStream f=new FileInputStream("C:\\Users\\Dell\\OneDrive\\Documents\\DemoData.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("Demo");
		int row=sh.getLastRowNum();
		System.out.println(row);
		for(int i=1;i<=5;i++) {
			
			String Email=sh.getRow(1).getCell(0).getStringCellValue();
			System.out.println(Email);

			String Password=sh.getRow(1).getCell(1).getStringCellValue();
			System.out.println(Password);
			
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(Email);
			Thread.sleep(2000);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(Password);
			Thread.sleep(2000);
			driver.findElement(By.name("login")).click();
			


		}
	}
}
