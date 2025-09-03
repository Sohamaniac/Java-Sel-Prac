package com.tjxself.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators using your provided XPaths
    private By emailInput = By.xpath("//input[@id='integrated-email']");
    private By continueButton = By.xpath("//input[@value='Continue']");
    private By shipToAddressButton = By.xpath("//span[normalize-space()='Ship To Address']");

    private By firstNameInput = By.xpath("//input[@id='shippingfirstNameInput']");
    private By lastNameInput = By.xpath("//input[@id='shippinglastNameInput']");
    private By addressInput = By.xpath("//input[@id='shippingstreetAddress1Input']");
    private By stateDropdown = By.xpath("//select[@id='stateSelect']");
    private By cityInput = By.xpath("//input[@id='shippingcityInput']");
    private By zipCodeInput = By.xpath("//input[@id='shippingpostalCodeInput']");
    private By phoneInput = By.xpath("//input[@id='shippingtelephoneInput1']");
    private By overlayUpdateButton = By.xpath("//div[@id='overlay']");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Step 1: Enter email and continue
    public void enterEmailAndContinue(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    // Step 2: Click "Ship To Address"
    public void clickShipToAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(shipToAddressButton)).click();
    }

    // Step 3: Fill shipping details
    public void fillShippingDetails(String firstName, String lastName, String address, String state, String city, String zip, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);

        WebElement stateElement = wait.until(ExpectedConditions.elementToBeClickable(stateDropdown));
        Select selectState = new Select(stateElement);
        selectState.selectByVisibleText(state); // e.g., "Washington"

        wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput)).sendKeys(city);
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCodeInput)).sendKeys(zip);
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);

        wait.until(ExpectedConditions.elementToBeClickable(overlayUpdateButton)).click();
    }
}
