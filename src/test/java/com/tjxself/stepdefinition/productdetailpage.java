package com.tjxself.stepdefinition;


import com.tjxself.pages.ProductDetailPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import com.tjxself.utils.TestContext;

public class productdetailpage {

    private TestContext testContext;
    private ProductDetailPage productDetailPage;

    public productdetailpage(TestContext context) {
        this.testContext = context;
        this.productDetailPage = new ProductDetailPage(testContext.getDriver());
    }
    
    @Given("I am on the Product Detail Page")
    public void siteProductDetailSteps() {
        // Driver is already initialized in TestContext and passed to ProductDetailPage
    }

    @And("I select Blue color")
    public void iSelectBlueColor() {
        productDetailPage.selectBlueColor();
    }

    @And("I select size M")
    public void iSelectSizeM() {
        productDetailPage.selectSizeM();
    }

    @And("I select quantity {string}")
    public void iSelectQuantity(String qty) {
        productDetailPage.selectQuantity(qty);
    }

    @And("I click Add to Bag")
    public void iClickAddToBag() {
        productDetailPage.clickAddToBag();
    }

    @Then("I click View Bag")
    public void iClickViewBag() {
        productDetailPage.clickViewBag();
    }

    // Optional single step for whole flow
    @And("I add the product to cart with quantity {string}")
    public void iAddTheProductToCartWithQuantity(String qty) {
        productDetailPage.addProductToCart(qty);
    }
}

