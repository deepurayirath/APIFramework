package cucmber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class) //import Junit package for running cucumber
@CucumberOptions(features="src/test/java/features",plugin ="json:target/jsonReports/cucumber-report.json",glue= {"stepDefenitions"})  //for running the Test runner file
public class TestRunner {
//tags= "@DeletePlace"
	//compile phase comes first in maven
	//then test happens
	//then verify happens which will be for html report generation
}
