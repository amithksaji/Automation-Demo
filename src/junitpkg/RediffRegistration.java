package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffRegistration {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void linktext() {
		List<WebElement> count=driver.findElements(By.tagName("a"));
		int linkCnt=count.size();
//		System.out.println("Total link count of this page is : "+linkCnt);
		if(linkCnt>30) {
			System.out.println("Greater than 30");
		}
		else
		{
			System.out.println("Less than 30");
		}
		
		String pageSrc=driver.getPageSource();
		if(pageSrc.contains("Create a Rediffmail account")) 
		{
			System.out.println("Name present");
		}
		else
		{
			System.out.println("Not present");
		}
	}
}
