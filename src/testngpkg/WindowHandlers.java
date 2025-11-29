package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlers {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	@Test
	public void windowHandle() throws Exception
	{
		String parentWndow=driver.getWindowHandle();
		System.out.println("Paren window title: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		
		Set<String> allwindows=driver.getWindowHandles();
		for(String handle:allwindows) {
			if(!handle.equalsIgnoreCase(parentWndow))
			{
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("//input[@name=\"emailid\"]")).sendKeys("abc");
				Thread.sleep(2000);
				driver.close();
			}
			driver.switchTo().window(parentWndow);
		}
	}

}
