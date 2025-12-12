package com.quantumheal.pages;


import com.assertthat.selenium_shutterbug.core.Shutterbug;
import com.quantumheal.config.Config;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GoogleHomePage extends BasePage {

    @Autowired
    private Config config;

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(xpath = "(//input[@value='Google Search'])[2] | //input[@name='btnK']")
    private WebElement googleSearchButton;

    @FindBy(xpath = "//textarea[@name='q']") // New Google UI (2025)
    private WebElement searchTextarea;

    public GoogleHomePage(WebDriver driver) {
        super(driver);
    }

    public GoogleHomePage open() {
        driver.get(config.baseUrl()); // https://www.google.com from properties
        Shutterbug.shootPage(driver).withName("Google-Home-Opened").save();
        return this;
    }

    public GoogleResultsPage searchFor(String query) {
        WebElement input = searchTextarea.isDisplayed() ? searchTextarea : searchBox;
        input.clear();
        input.sendKeys(query);
        input.sendKeys(Keys.ENTER); // Best practice: use ENTER instead of clicking button

        // Fallback click if needed (self-healing will handle if locator breaks)
        // googleSearchButton.click();

        return new GoogleResultsPage(driver);
    }
}
