package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPg {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
	}
	@Test
	public void dragDrop() {
	WebElement bankName=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
	WebElement bankDrop=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
	Actions act=new Actions(driver);
	act.dragAndDrop(bankName, bankDrop).perform();
	
	WebElement amt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
	WebElement bankamtDrop=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
	act.dragAndDrop(amt, bankamtDrop).perform();
	
	WebElement salesName=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
	WebElement salesDrop=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
	act.dragAndDrop(salesName, salesDrop).perform();

	WebElement salesamtDrop=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
	act.dragAndDrop(amt, salesamtDrop).perform();

	WebElement perfect=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
	perfect.click();
	String text=perfect.getText();
	System.out.println(text);
	}

}
