package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchCustomerPage {
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;

	public SearchCustomerPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		this.js = ((JavascriptExecutor)driver);
		PageFactory.initElements(driver, this);
	}

	By textEmail = By.id("SearchEmail");
	By textFirstName = By.id("SearchFirstName");
	By textLastName = By.id("SearchLastName");
	By textCompany = By.id("SearchCompany");
	By textCompanyRole = By.xpath("//ul[@class='select2-selection__rendered']");
	By drpdownIsActive = By.xpath("//select[@id='SearchIsActive']");
	By searchBtn = By.id("search-customers");
	By customersTable = By.xpath("//table[@id = 'customers-grid']");
	By tableRow = By.xpath("//table[@id = 'customers-grid']//tbody//tr");
	By tableColumn = By.xpath("//table[@id = 'customers-grid']//tbody//tr//td");

	public void setEmail(String mail) {
		driver.findElement(textEmail).clear();
		driver.findElement(textEmail).sendKeys(mail);
	}

	public void setFirstName(String fName) {
		driver.findElement(textFirstName).clear();
		driver.findElement(textFirstName).sendKeys(fName);
	}

	public void setLastName(String lName) {
		driver.findElement(textLastName).clear();
		driver.findElement(textLastName).sendKeys(lName);
	}

	public void setCompanyName(String companyName) {
		driver.findElement(textCompany).clear();
		driver.findElement(textCompany).sendKeys(companyName);
	}

	public void setRoles(String roles) {
		driver.findElement(textCompanyRole).clear();
		driver.findElement(textCompanyRole).sendKeys(roles);
	}

	public void selectActivedrpdown(String active) {
		WebElement actives = driver.findElement(drpdownIsActive);
		Select s = new Select(actives);
		s.selectByValue(active);

	}

	public void clicksearchBtn() {
		driver.findElement(searchBtn).click();

	}

	public int getNumRows() {
		int numrow = driver.findElements(tableRow).size();
		return numrow;
	}

	public int getNumCols() {
		int numCol = driver.findElements(tableColumn).size();
		return numCol;

	}

	public WebElement getCustomersTable() {
		return driver.findElement(customersTable);
	}
	
	public void scrollToCustomersTable() {
		js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(customersTable));	
	}

	public boolean SearchByCustomerByEmail(String email) {
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(customersTable)));
		boolean flag = false;
		int rowCount = getNumRows();
		for (int i = 1; i <= rowCount; i++) {
			String emailID = getCustomersTable()
					.findElement(By.xpath("//table[@id = 'customers-grid']/tbody/tr[" + i + "]/td[2]")).getText();
			if (emailID.equalsIgnoreCase(email)) {
				flag = true;
				break;
			}
		}

		return flag;
	}

	public boolean SearchByCustomerByName(String name) {
	    wait.until(ExpectedConditions.visibilityOf(driver.findElement(customersTable)));
	    boolean flag = false;

	    int rowCount = getNumRows();
	    for (int i = 1; i <= rowCount; i++) {   
	        String names = driver.findElement(
	            By.xpath("//table[@id='customers-grid']/tbody/tr[" + i + "]/td[3]"))
	            .getText().trim();

	        if (names.equalsIgnoreCase(name)) { 
	            flag = true;
	            break;
	        }
	    }

	    return flag;
	}
}
