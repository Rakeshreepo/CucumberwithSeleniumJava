package com.StepDefination;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features",
    glue = {"com.StepDefination", "com.env"},
    monochrome = true,
    dryRun = false,
    plugin = {
        "pretty",
        "html:target/HtmlReports/HtmlReport",
        "junit:target/JunitReports/reports4.xml",
        "json:target/JsonReports/reports4.json"
    }
)
public class TestRunner {
}