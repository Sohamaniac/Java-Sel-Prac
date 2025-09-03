 package com.tjxself.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import com.tjxself.utils.TestContext;
import com.tjxself.pages.HomePage;

public class homepage {

    private TestContext testContext;
    private HomePage homePage;

    public homepage(TestContext context) {
        this.testContext = context;
        this.homePage = new HomePage(testContext.getDriver());
    }

    @Given("I am on the TJX homepage")
    public void iAmOnTheTJXHomepage() {
        // Driver is already initialized in TestContext and passed to HomePage
    }

    @When("I navigate to the TJ Maxx site")
    public void iNavigateToTheTJMaxxSite() throws InterruptedException {
        homePage.goToTjMaxxSite();
    }

    @And("I search for {string}")
    public void iSearchFor(String product) {
        homePage.searchFor(product);
    }
}
 
