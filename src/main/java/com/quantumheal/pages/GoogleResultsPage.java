package com.quantumheal.pages;

import com.assertthat.selenium_shutterbug.core.Shutterbug;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GoogleResultsPage extends BasePage {

    @FindBy(css = "div.g h3")
    private List<WebElement> resultTitles;

    @FindBy(css = "div[data-async-context] a")
    private List<WebElement> resultLinks;

    @FindBy(id = "result-stats")
    private WebElement resultStats;

    public GoogleResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isResultPageLoaded() {
        return !resultTitles.isEmpty() || resultStats.isDisplayed();
    }

    public String getFirstResultTitle() {
        return resultTitles.get(0).getText();
    }

    public void captureResultsScreenshot() {
        Shutterbug.shootPage(driver)
                .withName("Google-Results")
                .save("./screenshots/");
    }

    public int getResultCount() {
        return resultTitles.size();
    }
}