package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonMouseHover {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void amazon() {
		WebElement acc=driver.findElement(By.xpath("//*[@id=\"nav-link-accountList-nav-line-1\"]"));
		Actions act=new Actions(driver);
		act.moveToElement(acc).perform();
		WebElement yourAcc=driver.findElement(By.xpath("//*[contains(@id,'nav-al-your-account')]/ul/li[1]/a"));
		yourAcc.click();
	}
}
