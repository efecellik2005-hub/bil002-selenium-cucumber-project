package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By error = By.cssSelector("[data-test='error']");
    private final By complete = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fill(String first, String last, String postal) {
        visible(firstName).sendKeys(first);
        visible(lastName).sendKeys(last);
        visible(postalCode).sendKeys(postal);
        clickable(continueButton).click();
    }

    public String errorMessage() {
        return visible(error).getText();
    }

    public void finish() {
        clickable(finishButton).click();
    }

    public String completionMessage() {
        return visible(complete).getText();
    }
}
