package az.abb.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DatePickerPage extends BasePage {

    private final By tarixInput     = By.id("datePicker");
    private final By tarixLabel     = By.id("dateValue");
    private final By tarixSaatInput = By.id("dateTimePicker");
    private final By tarixSaatLabel = By.id("dateTimeValue");

    public DatePickerPage(WebDriver driver) {
        super(driver);
        menyuAc("Date Picker");
    }

    private void deyerTeyinEt(By locator, String deyer) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input',  { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                el, deyer);
    }

    public DatePickerPage tarixYaz(String isoTarix) {
        deyerTeyinEt(tarixInput, isoTarix);
        return this;
    }

    public DatePickerPage tarixSaatYaz(String isoTarixSaat) {
        deyerTeyinEt(tarixSaatInput, isoTarixSaat);
        return this;
    }

    public String secilmisTarix() {
        return driver.findElement(tarixInput).getDomProperty("value");
    }

    public String secilmisTarixSaat() {
        return driver.findElement(tarixSaatInput).getDomProperty("value");
    }

    public String tarixLabelMetni() {
        return metniOxu(tarixLabel);
    }

    public String tarixSaatLabelMetni() {
        return metniOxu(tarixSaatLabel);
    }
}