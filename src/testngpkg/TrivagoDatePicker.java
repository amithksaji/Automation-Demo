package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDatePicker {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void trivagoDate() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//button[@data-testid=\"search-form-calendar\"]")).click();
		datePickmethod("January 2026","20","22");
		
	}
	public void datePickmethod(String CheckMonth, String CheckIn, String CheckOut) {
		while(true) {
			String month=driver.findElement(By.xpath("/html/body/div/div/div/section/div/div/div/div/div/div/div/div/div/div/div/div/div/h3")).getText();
			System.out.println("Month : "+month);
			if(month.equals(CheckMonth)) {
				break;
			}
			else
			{
				driver.findElement(By.xpath("//button[@data-testid=\"calendar-button-next\"]")).click();
			}
		}
		while(true) {
		List<WebElement> dates=driver.findElements(By.xpath("/html/body/div[1]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div/button"));
		boolean Clicked=false;
		for(WebElement dt:dates) {
			String dateTexts=dt.getText();
			if(dateTexts.equals(CheckIn))
			{
				dt.click();
				System.out.println("CheckIn "+CheckIn);
				Clicked = true;
				break;
			}
		}
			if(Clicked)break;
	}
			while (true) {
			List<WebElement> dates=driver.findElements(By.xpath("/html/body/div[1]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div/button"));
			boolean Clicked=false;
			for(WebElement dt:dates) {
				String dateTexts=dt.getText();
			if(dateTexts.equals(CheckOut)) {
				dt.click();
				System.out.println("CheckOut "+CheckOut);
				break;
			}
		}
			if(Clicked)break;
	}
	}
}
