package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsFBLogin {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void fblogin() {
		
		driver.findElement(By.xpath("//*[contains(@name,'email')]")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//*[contains(@name,'pass')]")).sendKeys("abc123");
		driver.findElement(By.xpath("//*[contains(@type,'submit')]")).click();
	}
	@After
	public void drop() {
//		driver.close();
	}
}
