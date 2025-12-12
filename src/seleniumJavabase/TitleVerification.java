package seleniumJavabase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		String Actualresult=driver.getTitle();
		System.out.println(Actualresult);
		String Expectedresult="google";
		
		if(Actualresult.equals(Expectedresult)) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
	}

}
