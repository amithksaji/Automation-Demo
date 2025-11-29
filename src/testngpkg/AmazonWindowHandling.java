package testngpkg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonWindowHandling {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void amazonWindowHandle() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[4]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
		String parentWindow=driver.getWindowHandle();
		Set<String>allwindows=driver.getWindowHandles();
		
		for(String handle:allwindows) {
			if(!handle.equalsIgnoreCase(parentWindow)) {
				driver.switchTo().window(handle);
				Thread.sleep(2000);
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("window.scrollBy(0,500)");
				Thread.sleep(5000);
				//driver.findElement(By.id("add-to-cart-button")).click();
				WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
				driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[10]/div[9]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[40]/div[1]/span/span/span/input")).click();
				driver.close();
				driver.switchTo().window(parentWindow);
				driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).click();
			}
		}
		
	}

}
