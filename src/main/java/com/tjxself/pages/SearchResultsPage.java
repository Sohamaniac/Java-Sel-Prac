package com.tjxself.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators
    private By menCategoryFilter = By.xpath("//input[@id='category-facet-5']"); // Checkbox
    private By sortDropdown = By.xpath("//a[@class='sort-title dropdown-toggle']"); // Sortby menu
    private By newestOption = By.xpath("//a[normalize-space()='newest']"); // Sortby menu option newest
    private By productTiles = By.cssSelector(".alt-image.image-swap.swap-off"); // All product tiles
    private By quickLookButton = By.xpath("//div[@id='style-1001083518']//a[contains(@class,'modal-trigger quick-look')][normalize-space()='Quick Look']"); // Appears on hover
    private By quickLookClose = By.xpath("//span[normalize-space()='X']"); // Close button
    private By productLink = By.cssSelector(".alt-image.image-swap.swap-off"); // Link to PDP

    // Constructor
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    // Step 1: Filter by Men category
    public void filterByMenCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(menCategoryFilter)).click();
    }

    // Step 2: Sort by Newest
    public void sortByNewest() {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(newestOption)).click();
    }

    // Step 3: Hover over first product and click Quick Look
    public void openQuickLookOnFirstProduct() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTiles));
        WebElement firstProduct = products.get(0);
        actions.moveToElement(firstProduct).perform();

        wait.until(ExpectedConditions.elementToBeClickable(quickLookButton)).click();
    }

    // Step 4: Close Quick Look modal
    public void closeQuickLook() {
        wait.until(ExpectedConditions.elementToBeClickable(quickLookClose)).click();
    }

    // Step 5: Click on first product to go to PDP
    public void clickFirstProduct() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productLink));
        products.get(0).click();
    }

    // Full flow method phase 2
    public void selectingProduct(){
        filterByMenCategory();
        sortByNewest();
        openQuickLookOnFirstProduct();
        closeQuickLook();
        clickFirstProduct();
    }
}
