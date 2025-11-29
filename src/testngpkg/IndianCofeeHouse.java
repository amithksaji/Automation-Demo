package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IndianCofeeHouse {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.indiancoffeehouse.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void cofeeHouse() {
		WebElement logo=driver.findElement(By.xpath("/html/body/section[1]/div/div/div/div/a/img"));
		if(logo.isDisplayed()) {
			System.out.println("Logo present");
		}
		else
		{
			System.out.println("Logo not present");
		}
	
		driver.findElement(By.linkText("WHO WE ARE")).click();
		driver.findElement(By.linkText("ABOUT US")).click();
		
		String expTitle="Indian Coffee House";
		String title=driver.getTitle();
		if(expTitle.equalsIgnoreCase(title)) {
		System.out.println("Title verified");
		}
		else {
			System.out.println("Title not match");
		}
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,850)");
		
		driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li")).click();
		
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]")).sendKeys("abcd");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]")).sendKeys("9876543210");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea")).sendKeys("Test");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/button")).click();
	}

}
