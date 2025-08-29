package tests;

import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.RegForm;

public class RegFormTest{
     Properties p;
     WebDriver driver;

  @Test
  public void test() throws Exception {
		
	   RegForm p1 =new RegForm(driver);
	   Thread.sleep(1000);
	   p1.enterFirstName(p.getProperty("FirstName"));
	   p1.enterLastName(p.getProperty("LastName"));
	   p1.selectGender("Male");
	   p1.course();
	   p1.enterStreetAddress(p.getProperty("Street_Address"));
	   p1.enterCity(p.getProperty("City"));
	   p1.enterState(p.getProperty("State"));
	   p1.enterPostalCode(p.getProperty("PinCode"));
	   p1.entercountry(p.getProperty("Country"));
	   p1.entermail(p.getProperty("Email"));
	   p1.enterDate("12/25/2024");
	   p1.enterMobileNumber("9025239872");
       p1.enterQuery("QUERY");
       p1.enterVerification("33");
       p1.clicksumbit();
  }

  @BeforeTest
  public void beforeTest() throws Exception {
	  
	// Load properties
	  	FileReader fr = new FileReader("C:\\Users\\santhosh.v\\Desktop\\Final Task\\VinothQaAcademy\\utility\\Data.properties");
		p = new Properties();
	    p.load(fr);
	    System.out.println("✓ Properties file loaded successfully");
	    
	  
	// Setup WebDriver
	    driver = new ChromeDriver();
		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
		System.out.println("✓ Chrome browser launched successfully");
		String title = driver.getTitle();
		System.out.println("Title: "+title);
		  
	// Navigate to URL
	     String Nv =driver.getWindowHandle();
	     driver.switchTo().newWindow(WindowType.TAB);
	     driver.get(p.getProperty("url1"));
	     driver.switchTo().window(Nv);
  }
}
