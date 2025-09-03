package com.tjxself.stepdefinition;

import com.tjxself.pages.CartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.tjxself.utils.TestContext;

public class cartpage {

    private TestContext testContext;
    private CartPage cartPage;

    // Constructor injection by Cucumber
    public cartpage(TestContext context) {
        this.testContext = context;
        this.cartPage = new CartPage(testContext.getDriver());
    }

    @Given("I am on Cart Page")
    public void iamonCartPage() {
        // Driver is already initialized in TestContext and passed to CartPage
    }

    @When("The user clicks See Details on the cart page")
    public void the_user_clicks_see_details_on_the_cart_page() {
        cartPage.clickSeeDetails();
    }

    @Then("The user closes the product details modal")
    public void the_user_closes_the_product_details_modal() {
        cartPage.closeDetailsModal();
    }

    @When("The user clicks Return Policy on the cart page")
    public void the_user_clicks_return_policy_on_the_cart_page() {
        cartPage.clickReturnPolicy();
    }

    @Then("The user closes the return policy modal")
    public void the_user_closes_the_return_policy_modal() {
        cartPage.closeReturnPolicyModal();
    }

    @Then("The user proceeds to checkout")
    public void the_user_proceeds_to_checkout() {
        cartPage.clickCheckout();
    }

    @Then("The user moves to checkout from cart page")
    public void the_user_moves_to_checkout_from_cart_page() {
        cartPage.moveToCheckout();
    }
}
