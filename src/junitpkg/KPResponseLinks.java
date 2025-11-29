package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KPResponseLinks {
	ChromeDriver driver;
	
	String link="https://keralaproperty.in/";
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get(link);
		driver.manage().window().maximize();
	}
	
	@Test
	public void responseKproperty() throws Exception {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total links : "+li.size());
		
		for(WebElement elem:li) {
			String links=elem.getAttribute("href");
			verifyRC(links);
		}
	}

	private void verifyRC(String links) throws Exception {
		URI ob=new URI(links);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int respCode=con.getResponseCode();
		
		if(respCode==200) {
			System.out.println(links+"---->>Successful link");
		}
		else if(respCode==404) {
			System.out.println(links+"----->>>Broken link");
		}
		else {
			System.out.println(links+"---->>>Other link");
		}
		
	}

}
