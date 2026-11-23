package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By itemName = By.cssSelector("[data-test='inventory-item-name']");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By checkout = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String itemName() {
        return text(itemName);
    }

    public void removeBackpack() {
        wait.until(currentDriver -> {
            if (currentDriver.findElements(itemName).isEmpty()) {
                return true;
            }
            tryClick(currentDriver, removeBackpack);
            return currentDriver.findElements(itemName).isEmpty();
        });
    }

    public boolean isEmpty() {
        return driver.findElements(itemName).isEmpty();
    }

    public void checkout() {
        wait.until(currentDriver -> {
            if (currentDriver.getCurrentUrl().contains("checkout-step-one.html")) {
                return true;
            }
            tryClick(currentDriver, checkout);
            return currentDriver.getCurrentUrl().contains("checkout-step-one.html");
        });
    }
}
