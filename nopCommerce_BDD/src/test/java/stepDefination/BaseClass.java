package stepDefination;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class BaseClass {
	public WebDriver driver;
	public LoginPage login;
	public AddCustomerPage customer;
	public SearchCustomerPage search;
	public Logger logger;
	public Properties prop;
	
	@SuppressWarnings("deprecation")
	public String randomStrings() {
	String generateString1 = RandomStringUtils.randomAlphabetic(5);
	return generateString1;
	
	}
}
