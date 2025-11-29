package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class FacebookPara {
	ChromeDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"l","p"})
	@Test
	public void fbpara(String l,String p) {
		driver.findElement(By.id("email")).sendKeys(l);;
		driver.findElement(By.id("pass")).sendKeys(p);;
		driver.findElement(By.name("login")).click();
//		System.out.println("Login : "+l);
//		System.out.println("Pass : "+p);
	}

}
