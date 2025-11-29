package testngpkg;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RediffAssert {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void checkAvail() {
		String expResult="Check availability";
		WebElement checkAva=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		String actResult=checkAva.getAttribute("value");
		Assert.assertEquals(expResult, actResult);
		System.out.println(actResult);
	}

}
