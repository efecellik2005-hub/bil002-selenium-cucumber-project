package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By title = By.cssSelector("[data-test='title']");
    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By cart = By.cssSelector("[data-test='shopping-cart-link']");
    private final By badge = By.cssSelector("[data-test='shopping-cart-badge']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpen() {
        return "Products".equals(visible(title).getText());
    }

    public void addBackpack() {
        clickable(addBackpack).click();
    }

    public int cartCount() {
        return Integer.parseInt(visible(badge).getText());
    }

    public void openCart() {
        clickable(cart).click();
    }
}
