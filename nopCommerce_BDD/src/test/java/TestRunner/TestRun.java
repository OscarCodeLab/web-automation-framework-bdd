package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Feature/Customer.feature",
    glue = "stepDefination",
    dryRun = false,
    monochrome = true,
    tags = "@functional",
    plugin = {
        "pretty",                                  // readable console output
        "html:target/HtmlReports/report.html",     // HTML report
        "json:target/JsonReports/report.json",     // JSON report
        "junit:target/JunitReports/report.xml"     // JUnit report
    }
)
public class TestRun {

}
