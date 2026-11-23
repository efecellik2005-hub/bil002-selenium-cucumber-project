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
        return "Products".equals(text(title));
    }

    public void addBackpack() {
        click(addBackpack);
    }

    public int cartCount() {
        return Integer.parseInt(text(badge));
    }

    public void openCart() {
        wait.until(currentDriver -> {
            if (currentDriver.getCurrentUrl().contains("cart.html")) {
                return true;
            }
            tryClick(currentDriver, cart);
            return currentDriver.getCurrentUrl().contains("cart.html");
        });
    }
}
