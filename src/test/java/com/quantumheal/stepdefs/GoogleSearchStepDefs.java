package com.quantumheal.stepdefs;

import com.quantumheal.pages.GoogleHomePage;
import com.quantumheal.pages.GoogleResultsPage;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.*;

public class GoogleSearchStepDefs {

    @Autowired
    private GoogleHomePage googleHomePage;

    @Autowired
    private GoogleResultsPage googleResultsPage;

    @Given("user is on Google homepage")
    public void userIsOnGoogleHomepage() {
        googleHomePage.open();
    }

    @When("user searches for {string}")
    public void userSearchesFor(String keyword) {
        googleHomePage.searchFor(keyword);
    }

    @Then("search results page should be displayed")
    public void searchResultsPageShouldBeDisplayed() {
        assertThat(googleResultsPage.isResultPageLoaded())
                .as("Google results page did not load properly")
                .isTrue();

        googleResultsPage.captureResultsScreenshot();
    }

    @Then("at least {int} search results should appear")
    public void atLeastSearchResultsShouldAppear(int minCount) {
        assertThat(googleResultsPage.getResultCount())
                .isGreaterThanOrEqualTo(minCount);
    }

    @Then("results should contain {string}")
    public void resultsShouldContain(String expectedText) {
        String firstTitle = googleResultsPage.getFirstResultTitle().toLowerCase();
        assertThat(firstTitle)
                .containsIgnoringCase(expectedText);
    }
}