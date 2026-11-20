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
        return visible(itemName).getText();
    }

    public void removeBackpack() {
        clickable(removeBackpack).click();
    }

    public boolean isEmpty() {
        return driver.findElements(itemName).isEmpty();
    }

    public void checkout() {
        clickable(checkout).click();
    }
}
