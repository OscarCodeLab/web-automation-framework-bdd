package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddCustomerPage {
    public WebDriver driver;
    public WebDriverWait wait;
    public JavascriptExecutor js ;
    public AddCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js  = ((JavascriptExecutor)driver);
        PageFactory.initElements(driver, this);
    }

    By customerMenuLink  = By.xpath("(//a[@class='nav-link']//p[normalize-space()='Customers'])[1]");
    By customerMenuItemLink  = By.xpath("(//p[contains(text(),'Customers')])[2]");
    By addCustomerBtn  = By.xpath("//a[@class='btn btn-primary']");
    By emailField  = By.id("Email");
    By passwordField  = By.id("Password");
    By firstNameField  = By.id("FirstName");
    By lastNameField  = By.id("LastName");
    By genderMale  = By.id("Gender_Male");
    By companyField  = By.id("Company");
    By isTaxExemptCheckBox  = By.id("IsTaxExempt");
    By removeRegistered  = By.xpath("//span[@role='presentation']");
    By customerRolesDropdown = By.xpath("(//ul[@class='select2-selection__rendered'])[2]");
    By customerRolesField = By.xpath("//span[@class='select2-results']//li[@role = 'option']");
    By vendorDropdown = By.xpath("//select[@id='VendorId']");
    By saveBtn = By.xpath("//button[@name='save']");

    public String getPageTitle() {
    String pageTitle = 	driver.getTitle();
    return pageTitle;
    }
    
    public void clickCustomerMenu() {
    	wait.until(ExpectedConditions.visibilityOf(driver.findElement(customerMenuLink)));
        driver.findElement(customerMenuLink).click();
    }

    public void clickCustomerMenuItem() {
    	wait.until(ExpectedConditions.visibilityOf(driver.findElement(customerMenuItemLink)));
        driver.findElement(customerMenuItemLink).click();
    }

    public void clickNewCustomer() {
        driver.findElement(addCustomerBtn).click();
    }

    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void setPassword(String pwd) {
        driver.findElement(passwordField).sendKeys(pwd);
    }

    public void setFirstName(String fName) {
        driver.findElement(firstNameField).sendKeys(fName);
    }

    public void setLastName(String lName) {
        driver.findElement(lastNameField).sendKeys(lName);
    }

    public void selectMaleGender() {
        driver.findElement(genderMale).click();
    }

    public void setCompany(String companyName) {
        driver.findElement(companyField).sendKeys(companyName);
    }

    public void clickIsTaxExempt()  {
        WebElement taxCheckBox = driver.findElement(isTaxExemptCheckBox);
        js.executeScript("arguments[0].scrollIntoView(true);", taxCheckBox); // scroll to element
        taxCheckBox.click(); 
        
    }

    
    public void clickRemoveRegistered() {
    	driver.findElement(removeRegistered).click();
    	//wait.until(ExpectedConditions.visibilityOf(driver.findElement(customerRolesDropdown)));
        driver.findElement(customerRolesDropdown).click();
    }
    
    public void clickCustomerRolesDropdown() throws InterruptedException {
    	Thread.sleep(3000);
        driver.findElement(customerRolesDropdown).click();
    }

    public void clickCustomerRoles(String role) {
       List<WebElement> fields =  driver.findElements(customerRolesField);
       wait.until(ExpectedConditions.visibilityOfAllElements(fields));
       for(WebElement field: fields) {
    	   
    	   if(field.getText().equalsIgnoreCase(role)) {
    		   field.click();
    		   break;
    	   }
       }
       driver.findElement(customerRolesDropdown).click();
    }

    public void selectVendor(String vendorName) {
        Select s = new Select(driver.findElement(vendorDropdown));
        s.selectByValue(vendorName);
    }

    public void clickSave() {
    	js.executeScript("window.scrollTo(0, 0);");
    	 wait.until(ExpectedConditions.visibilityOf(driver.findElement(saveBtn)));	
        driver.findElement(saveBtn).click();
    }
}
