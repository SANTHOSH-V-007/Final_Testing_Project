package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;


public class RegForm{
	
	WebDriver driver;
	
	// Locators
    By firstname = By.id("vfb-5");
    By lastName = By.id("vfb-7");
    By genderMale = By.id("vfb-31-1");
    By genderFemale = By.id("vfb-31-2");
    By genderOther = By.id("vfb-31-3");
    By streetAddress = By.id("vfb-13-address");
    By city = By.id("vfb-13-city");
    By state = By.id("vfb-13-state");
    By postalCode = By.id("vfb-13-zip");
    By course = By.id("vfb-20-1");
    By countryDropdown = By.id("vfb-13-country");
    By enteremail = By.id("vfb-14");
    By date = By.id("vfb-18");
    By mobileNumber = By.id("vfb-19");
    By query = By.id("vfb-23");
    By verification = By.id("vfb-3");
    By submitButton = By.id("vfb-4");
    
    public RegForm(WebDriver driver) {
        this.driver = driver;
        System.out.println("✓ Registration Form page object initialized");
    }

	 
  @Test
  // First Name 
  public void enterFirstName(String firstNameValue) throws Exception{
	   Thread.sleep(1000);
	   WebElement FirstName = driver.findElement(firstname);
	   FirstName.sendKeys(firstNameValue);
	   System.out.println("First Name: " + FirstName.getAttribute("value"));
  }
  
  // Last Name
  public void enterLastName(String lastNameValue) throws Exception {
	  Thread.sleep(1000);
	  WebElement LastName = driver.findElement(lastName);
	  LastName.sendKeys(lastNameValue);
	  System.out.println("Last Name: " + LastName.getAttribute("value"));
  }
  
  // Gender
  public void selectGender(String gender) {
      System.out.println("Selecting Gender: " + gender);
      switch (gender.toLowerCase()) {
          case "male":
              driver.findElement(genderMale).click();
              break;
          case "female":
              driver.findElement(genderFemale).click();
              break;
          case "other":
              driver.findElement(genderOther).click();
              break;
      }
  }
  
  // Course Interested
  public void course() throws Exception{
	  Thread.sleep(1000);
	  WebElement CourseName = driver.findElement(course);
	  CourseName.click();
	  System.out.println("Course Name: " + CourseName.getAttribute("value"));
}
  
  // Street Address
  public void enterStreetAddress(String address) throws Exception {
	  Thread.sleep(1000);
	  WebElement StreetName = driver.findElement(streetAddress);
	  StreetName.sendKeys(address);
	  System.out.println("Street Name: " + StreetName.getAttribute("value"));
  }
  
  // City
  public void enterCity(String cityName) throws Exception{
	  Thread.sleep(1000);
	  WebElement CityName = driver.findElement(city);
	  CityName.sendKeys(cityName);
	  System.out.println("City Name: " + CityName.getAttribute("value"));
  }
  
  // State
  public void enterState(String stateName) throws Exception{
	  Thread.sleep(1000);
	  WebElement StateName = driver.findElement(state);
	  StateName.sendKeys(stateName);
	  System.out.println("State Name: " + StateName.getAttribute("value"));
  }
  
  // ZipCode
  public void enterPostalCode(String zipCode) throws Exception{
	  Thread.sleep(1000);
	  WebElement pincode = driver.findElement(postalCode);
	  pincode.sendKeys(zipCode);
	  System.out.println("Pin Code: " + pincode.getAttribute("value"));
  }
  
  //Country
  public void entercountry(String country) throws Exception{
	  Thread.sleep(1000);
	  WebElement c = driver.findElement(countryDropdown);
	  Select dropdown = new Select(c);
	  dropdown.selectByVisibleText(country);
  }
  
  //Email
  public void entermail(String email) throws Exception{
	  Thread.sleep(1000);
	  WebElement Email = driver.findElement(enteremail);
	  Email.sendKeys(email);
	  System.out.println("Mail : " + Email.getAttribute("value"));
  }
  
  //Date of Demo
  public void enterDate(String dateValue) throws Exception{
	  Thread.sleep(1000);
	  WebElement DateDemo = driver.findElement(date);
	  DateDemo.sendKeys(dateValue);
	  System.out.println("Date of Demo: " + DateDemo.getAttribute("value"));
  }
  
  //Mobile Number
  public void enterMobileNumber(String mobile) throws Exception{
	  Thread.sleep(1000);
	  WebElement phone = driver.findElement(mobileNumber);
	  phone.sendKeys(mobile);
	  System.out.println("Mobile Number: " + phone.getAttribute("value"));
  }
  
  //Enter your query
  public void enterQuery(String queryText) throws Exception{
	  Thread.sleep(1000);
	  WebElement QueryMessage = driver.findElement(query);
	  QueryMessage.sendKeys(queryText);
	  System.out.println("Query Message: " + QueryMessage.getAttribute("value"));
  }
  
  //Verification
  public void enterVerification(String verificationCode) throws Exception{
	  Thread.sleep(1000);
	  WebElement VerificationCode = driver.findElement(verification);
	  VerificationCode.sendKeys(verificationCode);
	  System.out.println("verification Code: " + VerificationCode.getAttribute("value"));
  }
  
  //submit
  public void clicksumbit() {
	driver.findElement(submitButton).click();

  }

  
}
