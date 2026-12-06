package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        wait.until(currentDriver -> tryClick(currentDriver, locator));
    }

    protected boolean tryClick(WebDriver currentDriver, By locator) {
        try {
            WebElement element = ExpectedConditions.elementToBeClickable(locator).apply(currentDriver);
            if (element == null) {
                return false;
            }
            ((JavascriptExecutor) currentDriver).executeScript("arguments[0].click();", element);
            return true;
        } catch (StaleElementReferenceException exception) {
            return false;
        }
    }

    protected String text(By locator) {
        return wait.until(currentDriver -> {
            try {
                WebElement element = ExpectedConditions.visibilityOfElementLocated(locator).apply(currentDriver);
                return element == null ? null : element.getText();
            } catch (StaleElementReferenceException exception) {
                return null;
            }
        });
    }

    protected String nonEmptyText(By locator) {
        return wait.until(currentDriver -> {
            try {
                WebElement element = ExpectedConditions.visibilityOfElementLocated(locator).apply(currentDriver);
                if (element == null) {
                    return null;
                }
                String value = element.getText();
                return value == null || value.isBlank() ? null : value;
            } catch (StaleElementReferenceException exception) {
                return null;
            }
        });
    }
}
