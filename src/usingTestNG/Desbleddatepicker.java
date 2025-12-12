package usingTestNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Desbleddatepicker {
	WebDriver driver;
	String url="https://demo.automationtesting.in/Datepicker.html";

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
public void datePick() {
	driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
	while(true) {
		String MonthText=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
		System.out.println(MonthText);
		if(MonthText.equals("January 2026")) {
			break;
			
		}
		else {
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			
		}
		
	}
List<WebElement>datalist = driver.findElements(By.xpath("//div[@class='ui-datepicker-title']"));
for(WebElement dataElement:datalist) {
	String date=dataElement.getText();
	if(date.equals("12")) {
		dataElement.click();
		break;
	}
}
}

}
