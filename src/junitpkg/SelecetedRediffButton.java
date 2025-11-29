package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelecetedRediffButton {
	ChromeDriver driver;
	@Before 
	public void setUP() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void selected() {
		WebElement male=driver.findElement(By.xpath("//input[@value='m']"));
		WebElement female=driver.findElement(By.xpath("//input[@value='f']"));
		male.click();
		if(male.isSelected()) {
			System.out.println("Male Selected");
		}
		else if(female.isSelected())
		{
			System.out.println("Female Selected");
		}
		else {
			System.out.println("No selection : Default");
		}

	}
	

}
