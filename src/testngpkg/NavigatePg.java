package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NavigatePg {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	@Test
	public void navigation() throws Exception {
		driver.navigate().to("https://register.rediff.com/register/register.php?FormName=user_details");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.navigate().back();
		driver.navigate().forward();
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("abc");
		Thread.sleep(2000);
		driver.navigate().refresh();
		
	}

}
