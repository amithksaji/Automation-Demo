package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyLogin {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void loginproperty() {
		driver.findElement(By.id("ulogin")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("abc123");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	@After
	public void end() {
		driver.close();
	}
}
