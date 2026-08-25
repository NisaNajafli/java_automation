package az.abb.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void menyuAc(String ad) {
        By menyu = By.xpath("//*[contains(text(),'" + ad + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(menyu)).click();
    }

    protected void klik(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void yaz(By locator, String metn) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(metn);
    }

    protected String metniOxu(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected String deyeriOxu(By locator) {
        return driver.findElement(locator).getAttribute("value");
    }

    protected boolean secilibmi(By locator) {
        return driver.findElement(locator).isSelected();
    }
}
