package seleniumJunit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.Urls;

public class BrokenLink {
	WebDriver driver;
	String url="https://www.luminartechnolab.com/";
	@Before
	public void Demo(){
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	@Test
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
}
