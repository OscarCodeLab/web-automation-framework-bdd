package stepDefination;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass {

    private static final Logger logger = LogManager.getLogger(Steps.class);
    
    @Before
    public void setUp() throws IOException {
    	prop = new Properties();
    	FileInputStream fis = new FileInputStream( System.getProperty("user.dir") + "/src/test/resources/config.properties");
    	prop.load(fis);
    	String browser = prop.getProperty("browser").toLowerCase();
    	// Switch–case for browser
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                System.out.println("⚠ Invalid browser in config.properties. Defaulting to Chrome.");
                driver = new ChromeDriver();
                break;
        }

    }

    @Given("User launch chrome browser")
    public void user_launch_chrome_browser() throws IOException {
    	setUp();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        login = new LoginPage(driver);
        logger.info("browser launched and maximized.");
    }

    @When("User open URL {string}")
    public void user_open_url(String url) {
        driver.get(url);
        logger.info("Navigated to URL: {}", url);
    }

    @When("User enters email as {string} and password {string}")
    public void user_enters_email_as_and_password(String username, String password) {
        login.setUserName(username);
        login.setPassword(password);
        logger.info("Entered login credentials: Email = {}, Password = {}", username, password);
    }

    @When("Click on login")
    public void click_on_login() {
        login.clickLoginBtn();
        logger.info("Clicked on Login button.");
    }

    @Then("Page Title should be {string}")
    public void page_title_should_be(String actTitle) {
        if (driver.getPageSource().contains("Login was unsuccessful.")) {
            driver.close();
            logger.error("Login failed. Closing the browser.");
            Assert.assertTrue(false);
        } else {
            logger.info("Validating page title. Expected: {}, Actual: {}", actTitle, driver.getTitle());
            Assert.assertEquals(actTitle, driver.getTitle());
        }
    }

    // Customer Feature step Definition
    @When("User click on log out link")
    public void user_click_on_log_out_link() {
        login.clickLogoutBtn();
        logger.info("Clicked on Logout link.");
    }

    @After
    @And("close browser")
    public void close_browser() {
    	if(driver != null) {
        driver.quit();
        }
        logger.info("Browser closed.");
    }

    @Then("User can view DashBoard")
    public void user_can_view_dash_board() {
        customer = new AddCustomerPage(driver);
        String title = customer.getPageTitle();
        logger.info("Dashboard page title fetched: {}", title);
        Assert.assertEquals("Dashboard / nopCommerce administration", title);
    }

    @When("User click on customers Menu")
    public void user_click_on_customers_menu() {
        customer.clickCustomerMenu();
        logger.info("Clicked on Customers menu.");
    }

    @When("click on Customer menu Item")
    public void click_on_customer_menu_item() {
        customer.clickCustomerMenuItem();
        logger.info("Clicked on Customer menu item.");
    }

    @When("click on Add new button")
    public void click_on_add_new_button() {
        customer.clickNewCustomer();
        logger.info("Clicked on Add New Customer button.");
    }

    @Then("User can view Add new Customer Page")
    public void user_can_view_add_new_customer_page() {
        String title = customer.getPageTitle();
        logger.info("Add New Customer page title fetched: {}", title);
        Assert.assertEquals("Add a new customer / nopCommerce administration", title);
    }

    @When("User enter Customer info")
    public void user_enter_customer_info() throws InterruptedException {
        String email = randomStrings() + "@gmail.com";
        customer.setEmail(email);
        customer.setPassword("Test1234");
        customer.setFirstName("oscar");
        customer.setLastName("joy");
        customer.selectMaleGender();
        customer.setCompany("NairaLand");
        customer.clickIsTaxExempt();
        customer.clickRemoveRegistered();
        customer.clickCustomerRolesDropdown();
        customer.clickCustomerRoles("Guests");
        customer.selectVendor("1");

        logger.info("Entered new customer info: Email = {}, First Name = {}, Last Name = {}, Company = {}",
                email, "oscar", "joy", "NairaLand");
    }

    @When("Click on Save button")
    public void click_on_save_button() {
        customer.clickSave();
        logger.info("Clicked on Save button for new customer.");
    }

    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String string) {
        boolean status = driver.findElement(By.tagName("body")).getText()
                .contains("The new customer has been added successfully");
        logger.info("Confirmation message displayed: {}", status);
        Assert.assertTrue(status);
    }

    // Searching for Customer using Email ID
    @When("Enter the customer email")
    public void enter_the_customer_email() {
        search = new SearchCustomerPage(driver);
        search.setEmail("arthur_holmes@nopCommerce.com");
        logger.info("Entered customer email: {}", "arthur_holmes@nopCommerce.com");
    }

    @When("Click Search Button")
    public void click_search_button() {
        search.clicksearchBtn();
        logger.info("Clicked on Search button.");
    }

    @Then("User be able to found the mail in the search table")
    public void user_be_able_to_found_the_mail_in_the_search_table() {
        search.scrollToCustomersTable();
        boolean status = search.SearchByCustomerByEmail("arthur_holmes@nopCommerce.com");
        logger.info("Search result for email: {}", status);
        Assert.assertEquals(true, status);
    }

    // Searching for Customer using Name
    @When("Enter the customer First name")
    public void enter_the_customer_first_name() {
        search = new SearchCustomerPage(driver);
        search.setFirstName("Brenda");
        logger.info("Entered customer first name: {}", "Brenda");
    }

    @When("Enter the customer Last name")
    public void enter_the_customer_last_name() {
        search.setLastName("Lindgren");
        logger.info("Entered customer last name: {}", "Lindgren");
    }

    @Then("User should be able to find the name in the search table")
    public void user_should_be_able_to_find_the_name_in_the_search_table() {
        search.scrollToCustomersTable();
        boolean status = search.SearchByCustomerByName("Brenda Lindgren");
        Assert.assertEquals(true, status);
        logger.info("Search result for name 'Brenda Lindgren': {}", status);

    }
}
