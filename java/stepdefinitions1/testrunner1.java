package stepdefinitions1;

	import org.junit.runner.RunWith;

	import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

	//import io.cucumber.testng.AbstractTestNGCucumberTests;
	//import io.cucumber.testng.CucumberOptions;

	@SuppressWarnings("deprecation")
	@RunWith(Cucumber.class)
	@CucumberOptions(features = "src/test/resources/feature2/google.feature",
	glue= {"stepdefinitions1"},monochrome=true,
	plugin= {"pretty", "html:target/HtmlReports.html"})

public class testrunner1 { 
	}

	
