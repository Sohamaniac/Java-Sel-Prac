package com.tjxself.pages;

//import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
//import java.util.List;
import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    
    private By tjMaxxBusinesses = By.xpath("//a[@class='icon dropdown-toggle nav-link text-nowrap top-nav'][normalize-space()='Businesses']");
    private By tjMaxxBusiness = By.xpath("//a[@class='dropdown-items dropdown-item'][normalize-space()='Businesses']");
    private By tjMaxxBanner = By.xpath("//a[@href='/businesses/united-states/tj-maxx']//div[@class='card']//div[@class='card-img-overlay d-flex align-items-center justify-content-center']");
    private By shoptjx = By.xpath("(//a[contains(@class,'btn btn-black')])[1]");
    private By continuebutton = By.xpath("(//a[contains(@class,'btn modal__cta')])[1]");
    private By searchBox = By.id("search-input");
    private By searchButton = By.cssSelector("button.search-button");
    // More robust pop-up close locators
    private By[] popupCloseLocators = {
        By.xpath("//button[contains(text(), 'No Thanks')]"),
        By.xpath("//button[@aria-label='Close']"),
        By.cssSelector("button.modal__close"), // Generic close button
        By.cssSelector("div.modal-backdrop") // Click outside modal
    };
    private By overlay = By.cssSelector("div.modal-backdrop"); // General overlay element

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Generic method to close pop-ups more aggressively
    private void closePopups() {
        for (By locator : popupCloseLocators) {
            try {
                WebElement element = wait.withTimeout(Duration.ofSeconds(2)).until(ExpectedConditions.elementToBeClickable(locator));
                if (element.isDisplayed()) {
                    element.click();
                    System.out.println("Closed pop-up using locator: " + locator.toString());
                    // Wait for the overlay to disappear after closing a pop-up
                    wait.withTimeout(Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOfElementLocated(overlay));
                }
            } catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException | org.openqa.selenium.ElementClickInterceptedException e) {
                // Pop-up not found, not clickable, or intercepted, try next locator
                System.out.println("Attempt to close pop-up with " + locator.toString() + " failed: " + e.getMessage());
            }
        }
    }

    // Navigate from TJX to TJ Maxx site
    public void goToTjMaxxSite() throws InterruptedException {
        closePopups(); // Attempt to close any initial pop-ups
        wait.until(ExpectedConditions.visibilityOfElementLocated(tjMaxxBusinesses));
        wait.until(ExpectedConditions.elementToBeClickable(tjMaxxBusinesses)).click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(tjMaxxBusiness));
        wait.until(ExpectedConditions.elementToBeClickable(tjMaxxBusiness)).click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(tjMaxxBanner));
        wait.until(ExpectedConditions.elementToBeClickable(tjMaxxBanner)).click();

        closePopups(); // Attempt to close pop-ups after navigating to TJ Maxx
        
        // Wait for potential overlay to disappear after page load or pop-up dismissal
        wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(shoptjx));
            wait.until(ExpectedConditions.elementToBeClickable(shoptjx)).click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            System.out.println("ElementClickInterceptedException for shoptjx, attempting JavaScript click.");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(shoptjx));
        }
        
        closePopups(); // Attempt to close pop-ups after clicking Shop TJX
        
        wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(continuebutton));
            wait.until(ExpectedConditions.elementToBeClickable(continuebutton)).click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            System.out.println("ElementClickInterceptedException for continuebutton, attempting JavaScript click.");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(continuebutton));
        }
    }

    // Search functionality
    public void enterSearchTerm(String term) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys(term);
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    //Full flow method phase 1
    public void searchFor(String term) {
        enterSearchTerm(term);
        clickSearch();
    }
}
