package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginUrlKeralaProperty {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void keralaPro() throws Exception {
		
		driver.findElement(By.xpath("html/body/header/div[1]/div/a[1]")).click();
		driver.findElement(By.id("ulogin")).sendKeys("user123@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("User@123");
		driver.findElement(By.id("sub_logbtn")).click();
		
		Thread.sleep(2000); 
		
		String linka=driver.getCurrentUrl();
		String linkb="https://keralaproperty.in/member/myhome/";
		if(linka.equalsIgnoreCase(linkb)) {
			System.out.println("Logged in");
		}
		else {
			System.out.println("Not Logged in");
		}
	}
}
