package testngpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.ResponseCodec;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantaMonicaLinks {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlLoading() {
		driver.get("https://santamonicaedu.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void links() throws Exception {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total links: "+li.size());
		for(WebElement ele:li) {
			String lin=ele.getAttribute("href");
			
			URI ob=new URI(lin);
			HttpURLConnection con= (HttpURLConnection)ob.toURL().openConnection();

			int responseCode=con.getResponseCode();
			if(responseCode==404) {
			System.out.println(lin+"----->>>Broken link");
			}
			else {
			System.out.println(lin+"---->>Normal Link");
			}	
			}
		
 	}

}
