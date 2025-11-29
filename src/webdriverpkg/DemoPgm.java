package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoPgm {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();//to open browser
		driver.get("https://www.google.com/");// to launch/load web application or URL
		driver.manage().window().maximize();//to maximize
//		driver.close();// to close current window
//		driver.quit();// to close window browser

	}

}
