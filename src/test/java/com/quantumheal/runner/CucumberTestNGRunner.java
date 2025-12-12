// src/test/java/com/quantumheal/runner/CucumberTestNGRunner.java
package com.quantumheal.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.quantumheal.stepdefs", "com.quantumheal.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-html-report",
                "json:target/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",     // Allure
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // Extent
        },
        monochrome = true,
        tags = "@smoke or @regression"
)
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}