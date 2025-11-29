package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisplayAlertPg {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/ACER/Desktop/site.html");
		driver.manage().window().maximize();
	}
	@Test
	public void alertDisplay() throws Exception  {
		driver.findElement(By.xpath("html/body/input[1]")).click();
		
		Alert a=driver.switchTo().alert();
		Thread.sleep(2000);// wait for seconds
		String alerttxt=a.getText();
		System.out.println(alerttxt);
		a.accept();//accept() or dismiss()
		

		driver.findElement(By.xpath("html/body/input[2]")).sendKeys("Amith");
		driver.findElement(By.xpath("html/body/input[3]")).sendKeys("K Saji");
//		driver.findElement(By.xpath("html/body/input[4]")).submit();		
		
	}

}
