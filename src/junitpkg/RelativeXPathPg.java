package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXPathPg {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void relativelogin() {
		//Relative XPath : //tag name[@attribute name='Value']
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail.com");
		
		WebElement userName=driver.findElement(By.xpath("//input[@id='pass']"));
		userName.sendKeys("abc123");
		
		driver.findElement(By.xpath("//button[@name='login']")).click();
	}
	@After
	public void drop() {
		driver.close();
	}

}
