package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodePg {
	ChromeDriver driver;
	
	@Before
	public void setUP() {
		driver=new ChromeDriver();
		driver.get(link);
		driver.manage().window().maximize();
	}
	String link="https://www.facebook.com/";
	
	@Test
	public void responseCode() throws Exception {
		URI ob=new URI(link);  //link connection open
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection(); //type casting
		int responseCode=con.getResponseCode();
		System.out.println(responseCode);
		
		if(responseCode==200)
		{
			System.out.println(link+"----->> is successful link");
		}
		else if(responseCode==404)
		{
			System.out.println("Broken link");
		}
		else
		{
			System.out.println("Other link");
		}
	}

}
