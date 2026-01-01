package mavenproject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
	WebDriver driver;
	Properties pro=new Properties();
	
	  @BeforeSuite
	  public void beforeSuite() throws IOException
	  {
			System.out.println("hello selenium");
			System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver=new ChromeDriver();
			
			FileInputStream fis=new FileInputStream("/src/test/resources/log4j.properties");
			pro.load(fis);
	  }

	  @BeforeTest
	  public void getURL()
	  {
			driver.get(pro.getProperty("url"));
	  }
	  @BeforeClass
	  public void beforeClass()
	  {
		  driver.manage().window().maximize();
	  }
	  @BeforeMethod
	  public void getCookies() 
	  {
		  Set co=driver.manage().getCookies();
		  int size=co.size();
		  
		  System.out.println("total number of cookies--" +size);
		  
	  }
	  @Test
	  public void login()
	  {
		  driver.findElement(By.name("userName")).sendKeys("CJC");
		  driver.findElement(By.name("password")).sendKeys("CJC@123");
		  driver.findElement(By.name("submit")).click();
	  }
  
  


  @AfterMethod
  public void afterMethod() {
  }

  

  @AfterClass
  public void afterClass() throws IOException 
  {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("src//test//resources//screenshot//photo1.png"));
  }


  @AfterTest
  public void afterTest() {
  }


  @AfterSuite
  public void afterSuite() {
  }

}
