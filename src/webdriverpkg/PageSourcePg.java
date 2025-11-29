package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageSourcePg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String pageSrc=driver.getPageSource();
		System.out.println(pageSrc);
		driver.quit();
	
		if(pageSrc.contains("Gmail"))
		{
			System.out.println("Text Present");
		}
		else
		{
			System.out.println("Text Missing");
		}
	}

}
