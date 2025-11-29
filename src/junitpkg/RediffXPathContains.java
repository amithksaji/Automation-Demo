package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffXPathContains {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void CheckAvailability() {
		driver.findElement(By.xpath("//*[contains(@name,'name')]")).sendKeys("Abcd");
		driver.findElement(By.xpath("//*[contains(@id,'login')]")).sendKeys("abcd");
		driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
		driver.findElement(By.xpath("//*[contains(@name,'passwd')]")).sendKeys("abc123");
		driver.findElement(By.xpath("//*[contains(@name,'confirm_passwd')]")).sendKeys("abc1234");
		
		//partial way to locate from parent class to sub
		driver.findElement(By.xpath("//*[@id='div_altemail']/div/div/input")).sendKeys("qwertyuiop@mail.com");
	}
	
	@After
	public void stoped() {
//		driver.close();
	}
}
