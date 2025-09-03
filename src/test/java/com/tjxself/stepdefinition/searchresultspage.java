package com.tjxself.stepdefinition;
import com.tjxself.pages.SearchResultsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import com.tjxself.utils.TestContext;

    
public class searchresultspage {
    
    private TestContext testContext;
    private SearchResultsPage searchResultsPage;
    
    public searchresultspage(TestContext context) {
        this.testContext = context;
        this.searchResultsPage = new SearchResultsPage(testContext.getDriver());
    }

    @Then("I am on SearchResultPage")
    public void iamonsearchresultspage() {
        // Driver is already initialized in TestContext and passed to SearchResultsPage
    }

    @And("I filter results by Men category")
    public void iFilterResultsByMenCategory() {
        searchResultsPage.filterByMenCategory();
    }

    @And("I sort the results by Newest")
    public void iSortTheResultsByNewest() {
        searchResultsPage.sortByNewest();
    }

    @And("I open Quick Look for the first product")
    public void iOpenQuickLookForTheFirstProduct() {
        searchResultsPage.openQuickLookOnFirstProduct();
    }

    @And("I close the Quick Look modal")
    public void iCloseTheQuickLookModal() {
        searchResultsPage.closeQuickLook();
    }

    @Then("I click the first product to go to PDP")
    public void iClickTheFirstProductToGoToPDP() {
        searchResultsPage.clickFirstProduct();
    }

    // Optional: Single combined step if you want to use your flow method
    @And("I select a product from search results")
    public void iSelectAProductFromSearchResults() {
        searchResultsPage.selectingProduct();
    }
}
