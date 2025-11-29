package testngpkg;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ebayAssertion {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		}
	@Test
	public void titleAssert() { 
		String expTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
		String actTitle=driver.getTitle();
		System.out.println("Actual Title: "+actTitle);
		Assert.assertEquals(expTitle, actTitle);
	}
	@Test
	public void logoAssert() {
		Boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]")).isDisplayed();
		Assert.assertTrue(logo);
		System.out.println("Logo Present");
	}

}
