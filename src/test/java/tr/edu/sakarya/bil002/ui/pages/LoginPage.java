package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
        visible(username);
    }

    public void login(String user, String pass) {
        visible(username).sendKeys(user);
        visible(password).sendKeys(pass);
        clickable(loginButton).click();
    }

    public String errorMessage() {
        return visible(error).getText();
    }
}
