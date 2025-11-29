package junitpkg;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookResponseCode {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get(link);
		driver.manage().window().maximize();
	}
	String link="https://www.facebook.com/";
	
	@Test
	public void responseFB() throws Exception {
		List <WebElement> li=driver.findElements(By.tagName("a"));
		int linkCount=li.size();
		System.out.println("Total number of links : "+linkCount);
		
		for(WebElement elements:li) {
			String link=elements.getAttribute("href");
			verifyRC(link); //method
		}
	}

	private void verifyRC(String link) throws Exception {
		
		URI ob=new URI(link); //link connection open
		HttpsURLConnection con=(HttpsURLConnection)ob.toURL().openConnection();//type casting
		int responseCode=con.getResponseCode();
		
//		System.out.println(responseCode);
		
		if(responseCode==200)
		{
			System.out.println(link+"----->> is successful link");
		}
		else if(responseCode==404)
		{
			System.out.println(link+"---->>Broken link");
		}
		else
		{
			System.out.println(link+"----->>Other link");
		}
	}
}
