// src/main/java/com/quantumheal/pages/BasePage.java
package com.quantumheal.pages;


import com.assertthat.selenium_shutterbug.core.Shutterbug;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void captureFullPageScreenshot(String name) {
        Shutterbug.shootPage(driver)
                .withName(name)
                .save("./screenshots/");
    }
}