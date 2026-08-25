package az.abb.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProgressBarPage extends BasePage {

    private final By bar      = By.id("pgBar");
    private final By deyerVal = By.id("pgVal");
    private final By startBtn = By.id("pgStart");
    private final By stopBtn  = By.id("pgStop");
    private final By resetBtn = By.id("pgReset");

    public ProgressBarPage(WebDriver driver) {
        super(driver);
        menyuAc("Progress Bar");
    }

    public ProgressBarPage basla() {
        klik(startBtn);
        return this;
    }

    public ProgressBarPage dayandir() {
        klik(stopBtn);
        return this;
    }

    public ProgressBarPage sifirla() {
        klik(resetBtn);
        return this;
    }

    public int deyer() {
        return Integer.parseInt(driver.findElement(bar).getDomAttribute("aria-valuenow"));
    }

    public String deyerMetni() {
        return metniOxu(deyerVal);
    }

    public ProgressBarPage deyeriGozle(int minimum) {
        wait.until(d -> deyer() >= minimum);
        return this;
    }

    public boolean deyerDeyisdi(int evvelkiDeyer, int saniye) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(saniye))
                    .until(d -> deyer() != evvelkiDeyer);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
