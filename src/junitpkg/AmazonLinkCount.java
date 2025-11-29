package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLinkCount {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void amazonlnkcount() {
		List<WebElement> amazonl=driver.findElements(By.tagName("a"));
		int amazonlink=amazonl.size();
		System.out.println("Total link present : "+amazonlink);
		
		for(WebElement amz:amazonl)
		{
			String linkamz=amz.getAttribute("href");
			String textamz=amz.getText();
			System.out.println(textamz+"----------->>"+linkamz);
		}
	}
}
