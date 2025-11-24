package CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features/program1.feature",
glue = "stepDefinitions", monochrome = true)

public class TestNGRunner extends AbstractTestNGCucumberTests {

}
