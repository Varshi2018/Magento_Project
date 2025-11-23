package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
features = "src/test/resources/feature",
dryRun = true,
snippets = io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE,

glue = {"stepdefinition" ,"hooks"},

plugin = {"pretty", "html:target/cucumber-html-report", "json:target/cucumber.json",
"junit:target/cucumber-reports/cucumber.xml"},
monochrome = true)


public class TestRunner {
	

}
