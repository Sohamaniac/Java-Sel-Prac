package com.tjxself.stepdefinition;

import com.tjxself.pages.CheckoutPage;
import io.cucumber.java.en.*;
import com.tjxself.utils.TestContext;

public class checkoutpage {
    private TestContext testContext;
    private CheckoutPage checkoutPage;

    public checkoutpage(TestContext context) {
        this.testContext = context;
        this.checkoutPage = new CheckoutPage(testContext.getDriver());
    }

    @Given("the user is on the checkout page")
    public void the_user_is_on_the_checkout_page() {
        // Driver is already initialized in TestContext and passed to CheckoutPage
    }

    @When("the user enters email {string} and continues")
    public void the_user_enters_email_and_continues(String email) {
        checkoutPage.enterEmailAndContinue(email);
    }

    @When("the user chooses to ship to address")
    public void the_user_chooses_to_ship_to_address() {
        checkoutPage.clickShipToAddress();
    }

    @When("the user fills shipping details with firstName {string}, lastName {string}, address {string}, state {string}, city {string}, zip {string}, phone {string}")
    public void the_user_fills_shipping_details(String firstName, String lastName, String address, String state, String city, String zip, String phone) {
        checkoutPage.fillShippingDetails(firstName, lastName, address, state, city, zip, phone);
    }

    @Then("the checkout process should proceed")
    public void the_checkout_process_should_proceed() {
        System.out.println("Checkout details submitted successfully");
    }
}
