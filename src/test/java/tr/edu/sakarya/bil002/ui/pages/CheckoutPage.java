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
        wait.until(currentDriver -> {
            if (currentDriver.getCurrentUrl().contains("checkout-step-two.html")
                    || !currentDriver.findElements(error).isEmpty()) {
                return true;
            }
            tryClick(currentDriver, continueButton);
            return currentDriver.getCurrentUrl().contains("checkout-step-two.html")
                    || !currentDriver.findElements(error).isEmpty();
        });
    }

    public String errorMessage() {
        return text(error);
    }

    public void finish() {
        wait.until(currentDriver -> {
            if (currentDriver.getCurrentUrl().contains("checkout-complete.html")) {
                return true;
            }
            tryClick(currentDriver, finishButton);
            return currentDriver.getCurrentUrl().contains("checkout-complete.html");
        });
    }

    public String completionMessage() {
        return text(complete);
    }
}
