package testngpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NetflixDataDriven {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test
	public void pinterestDriven() throws IOException  {
		driver.get("https://www.netflix.com/in/login?serverState=%7B%22realm%22%3A%22growth%22%2C%22name%22%3A%22LOGIN%22%2C%22clcsSessionId%22%3A%22032bd59a-4e29-4123-ac1e-14c8dde08295%22%2C%22sessionContext%22%3A%7B%22session-breadcrumbs%22%3A%7B%22funnel_name%22%3A%22loginWeb%22%7D%7D%7D");
		FileInputStream fileSh=new FileInputStream("E:\\Software Testing\\Trial\\Book1.xlsx");
		XSSFWorkbook wrkbk=new XSSFWorkbook(fileSh);
		XSSFSheet sht=wrkbk.getSheet("sheet1");
		int rowCnt=sht.getLastRowNum();
		
		for(int i=1;i<=rowCnt;i++)
		{
			String username=sht.getRow(i).getCell(0).getStringCellValue();
			System.out.println("Username : "+username);
			String password=sht.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Password : "+password);
			driver.findElement(By.xpath("//*[@id=\":R1alal9lbamlaql76:\"]")).clear();
			driver.findElement(By.xpath("//*[@id=\":R1alal9lbamlaql76:\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\":Raj8qlel9lbamlaql76:\"]")).clear();
			driver.findElement(By.xpath("//*[@id=\":Raj8qlel9lbamlaql76:\"]")).sendKeys(password);
			driver.findElement(By.xpath("//*[@id=\"appMountPoint\"]/div/div/div/div/div/div[2]/div/form/div/div/div/div/div/div/div/div[1]/div/div/div[3]/div/div/div[2]/button")).click();
		}
	}

}
