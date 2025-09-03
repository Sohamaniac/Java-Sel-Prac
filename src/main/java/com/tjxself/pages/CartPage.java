package com.tjxself.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By seeDetailsLink = By.xpath("//div[@id='closeness-text-container']//a[@class='modal-trigger'][normalize-space()='See Details']");
    private By closeDetailsButton = By.xpath("//span[normalize-space()='X']");
    private By returnPolicyLink = By.xpath("//span[@class='returnText']");
    private By closeReturnPolicyButton = By.xpath("//span[normalize-space()='X']");
    private By checkoutTopButton = By.xpath("//input[@data-tag-pos='checkout top']");
    private By checkoutBottomButton = By.xpath("//input[@data-tag-pos='checkout bottom']");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Step 1: View product details
    public void clickSeeDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(seeDetailsLink)).click();
    }

    // Step 2: Close product details modal
    public void closeDetailsModal() {
        wait.until(ExpectedConditions.elementToBeClickable(closeDetailsButton)).click();
    }

    // Step 3: View return policy
    public void clickReturnPolicy() {
        wait.until(ExpectedConditions.elementToBeClickable(returnPolicyLink)).click();
    }

    // Step 4: Close return policy modal
    public void closeReturnPolicyModal() {
        wait.until(ExpectedConditions.elementToBeClickable(closeReturnPolicyButton)).click();
    }

    // Step 5: Proceed to checkout
    public void clickCheckout() {
        if (driver.findElements(checkoutTopButton).size() > 0)/*checking whether the top checkout button exists on the page before trying to click it
        */ {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutTopButton)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutBottomButton)).click();
        }
    }

    // Full flow method phase 4
    public void moveToCheckout(){
        clickSeeDetails();
        closeDetailsModal();
        clickReturnPolicy();
        closeReturnPolicyModal();
        clickCheckout();
    }
}
