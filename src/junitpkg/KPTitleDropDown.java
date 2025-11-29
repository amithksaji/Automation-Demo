package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KPTitleDropDown {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void keralaProperty() {
	
		String pageTitle=driver.getTitle();
		System.out.println(pageTitle);
		
		WebElement district=driver.findElement(By.xpath("//select[contains(@id,'saledistrict')]"));
		Select districtlist=new Select(district);
		districtlist.selectByValue("8");
		
		WebElement logo=driver.findElement(By.xpath("//*[contains(@alt,'Kerala Property')]"));
		if(logo.isDisplayed())
		{
			System.out.println("Logo present");
		}
		else
		{
			System.out.println("Logo not present");
		}
	}
}
