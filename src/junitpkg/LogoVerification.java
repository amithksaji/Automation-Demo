package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void logoVerify() {
		WebElement logo=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		boolean logopresent=logo.isDisplayed();
		
		if(logopresent) {
			System.out.println("Logo present");
		}
		else
		{
			System.out.println("Logo not present");
		}
	}

}
