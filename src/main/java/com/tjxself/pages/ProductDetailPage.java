package com.tjxself.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductDetailPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By blueColorOption = By.xpath("//a[@aria-label='Blue']//img[@role='presentation']");
    private By sizeMOption = By.xpath("//span[@role='presentation'][normalize-space()='M']");
    private By quantityDropdown = By.id("quantity-1001083518");
    private By addToBagButton = By.xpath("//input[@id='addItemToOrder']");
    private By viewBagButton = By.xpath("//a[@class='checkout-btn']");

    // Constructor
    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Step 1: Select color
    public void selectBlueColor() {
        wait.until(ExpectedConditions.elementToBeClickable(blueColorOption)).click();
    }

    // Step 2: Select size M
    public void selectSizeM() {
        wait.until(ExpectedConditions.elementToBeClickable(sizeMOption)).click();
    }

    // Step 3: Select quantity
    public void selectQuantity(String quantityValue) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(quantityDropdown));
        Select select = new Select(dropdown);
        select.selectByValue(quantityValue); // e.g., "2"
    }

    // Step 4: Add to bag
    public void clickAddToBag() {
        wait.until(ExpectedConditions.elementToBeClickable(addToBagButton)).click();
    }

    // Step 5: View bag from popup
    public void clickViewBag() {
        wait.until(ExpectedConditions.elementToBeClickable(viewBagButton)).click();
    }

    // Full flow method phase 3
    public void addProductToCart(String quantityValue) {
        selectBlueColor();
        selectSizeM();
        selectQuantity(quantityValue);
        clickAddToBag();
        clickViewBag();
    }
}
