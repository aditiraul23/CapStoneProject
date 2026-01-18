package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/resources/feature/medicare.feature",
		//Glue we define the package name where the step definitions
		glue= {"stepDef","hooks"},
		plugin = {
				
		"pretty","html:target/cucumber-reports.html"
				
				//"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		}
		
		
)
public class testRunner extends AbstractTestNGCucumberTests {

}

		
