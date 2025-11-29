package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class guru99DemoSite {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	@Test
	public void rightClickActions() throws Exception {
		WebElement rightClickButton =driver.findElement(By.xpath("//*[contains(@class,'context-menu-one btn btn-neutral')]"));
		WebElement doubleClickButton =driver.findElement(By.xpath("//button[contains(@ondblclick,'myFunction()')]"));
		Actions act=new Actions(driver);
		act.contextClick(rightClickButton).perform();
		WebElement editOption=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
		editOption.click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		act.doubleClick(doubleClickButton).perform();
		Thread.sleep(1000);
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
	}
}
