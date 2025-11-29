package testngpkg;




import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class screenShotPg {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/ACER/Desktop/site.html");
		driver.manage().window().maximize();
	}
	@Test
	public void screenShot() throws IOException {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("E:\\Software Testing\\ScreenshotPg.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File buttonImg=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttonImg, new File("./screenshot/buttonImg.png"));
	}
}
