package projectmaventestnglog4jproperties;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demoproject
{
	WebDriver driver;
	
	@BeforeSuite
	public void openDriver()
	{
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
	}
	
	@BeforeTest
	public void getURL()
	{
		driver.get("https://demo.guru99.com/test/newtours/register.php");

	}
	
	@BeforeClass
	public void maximize()
	{
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void getcookies()
	{
		
		 Set co=driver.manage().getCookies();
		 int size=co.size();
		  
		 System.out.println("total number of cookies--" +size);
		  
	}
	
	@Test
	public void register()
	{
		driver.findElement(By.name("firstName")).sendKeys("Nilam");
		driver.findElement(By.name("lastName")).sendKeys("Saste");
		driver.findElement(By.name("phone")).sendKeys("9821494903");
		driver.findElement(By.name("userName")).sendKeys("nilam.r.mandhare@gmail.com");
		
		driver.findElement(By.name("kothrud")).sendKeys("cjc");
		driver.findElement(By.name("city")).sendKeys("cjc");
		driver.findElement(By.name("state")).sendKeys("cjc");
		driver.findElement(By.name("postalCode")).sendKeys("cjc");
		
		WebElement w=driver.findElement(By.tagName("select"));
		Select s=new Select(w);
		s.selectByIndex(2);
		
		
		driver.findElement(By.name("email")).sendKeys("cjc");
		driver.findElement(By.name("password")).sendKeys("cjc");
		driver.findElement(By.name("confirmPassword")).sendKeys("cjc");
	}
	
	@Test
	public void login()
	{
		  driver.findElement(By.name("userName")).sendKeys("CJC");
		  driver.findElement(By.name("password")).sendKeys("CJC@123");
		  driver.findElement(By.name("submit")).click();
	}
	
	@Test
	public void flightBooking()
	{
	}
	
}
