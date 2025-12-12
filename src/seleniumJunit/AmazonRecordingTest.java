package seleniumJunit;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.core.IsNot.not;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import java.util.*;
import java.net.MalformedURLException;
import java.net.URL;
public class AmazonRecordingTest {
  private WebDriver driver;
  private Map<String, Object> vars;
  JavascriptExecutor js;
  @Before
  public void setUp() {
    driver = new FirefoxDriver();
    js = (JavascriptExecutor) driver;
    vars = new HashMap<String, Object>();
  }
  @After
  public void tearDown() {
    driver.quit();
  }
  @Test
  public void amazonRecording() {
    driver.get("https://www.google.com/?zx=1765170189025&no_sw_cr=1");
    driver.manage().window().setSize(new Dimension(1295, 687));
    driver.findElement(By.id("APjFqb")).sendKeys("amazon.in");
    driver.findElement(By.cssSelector("#jZ2SBf > .wM6W7d > span")).click();
    {
      WebElement element = driver.findElement(By.cssSelector(".fdYsqf > .CCgQ5 > span"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).perform();
    }
    driver.findElement(By.cssSelector(".fdYsqf > .CCgQ5 > span")).click();
    js.executeScript("window.scrollTo(0,0)");
    driver.findElement(By.id("twotabsearchtextbox")).click();
    driver.findElement(By.cssSelector(".s-heavy")).click();
    driver.findElement(By.id("nav-search-submit-button")).click();
    driver.close();
  }
}
