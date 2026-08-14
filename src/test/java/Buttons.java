import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Buttons {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://anarabbas.com/labs/auto-lab");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        WebElement menyu = driver.findElement(By.cssSelector("button[data-p='btn']"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", menyu);
        menyu.click();

        WebElement primaryBtn  = driver.findElement(By.id("clickBtn"));
        WebElement doubleBtn   = driver.findElement(By.id("dblBtn"));
        WebElement rightBtn    = driver.findElement(By.id("rcBtn"));
        WebElement disabledBtn = driver.findElement(By.cssSelector(".pg-panel[data-panel='btn'] button[disabled]"));
        WebElement netice      = driver.findElement(By.id("btnNote"));


        js.executeScript("arguments[0].scrollIntoView({block:'center'});", netice);


        System.out.println("1) duyme getText(): [" + primaryBtn.getText() + "]");
        System.out.println("1) duyme getAttribute(value): [" + primaryBtn.getAttribute("value") + "]");


        System.out.println("2) " + primaryBtn.getText() + " / " + doubleBtn.getText()  + " / " + rightBtn.getText() + " / " + disabledBtn.getText());


        System.out.println("3) primary gorunur? " + primaryBtn.isDisplayed());
        System.out.println("3) disabled gorunur? " + disabledBtn.isDisplayed());



        System.out.println("4) primary aktivdir? " + primaryBtn.isEnabled());
        System.out.println("4) disabled aktivdir? " + disabledBtn.isEnabled());
        System.out.println("4) disabled atributu: " + disabledBtn.getAttribute("disabled"));


        primaryBtn.click();
        System.out.println("5) Netice: " + netice.getText());



        primaryBtn.click();
        primaryBtn.click();
        primaryBtn.click();
        System.out.println("6) 3 klikden sonra: " + netice.getText());



        actions.doubleClick(doubleBtn).perform();
        System.out.println("7) Double click: " + netice.getText());



        actions.contextClick(rightBtn).perform();
        System.out.println("8) Right click: " + netice.getText());



        if (disabledBtn.isEnabled()) {
            disabledBtn.click();
            System.out.println("9) Klik olundu");
        } else {
            System.out.println("9) Duyme disableddir");
        }


        try {
            disabledBtn.click();
            System.out.println("10) Disabled duyme klik qebul etdi");
        } catch (ElementNotInteractableException e) {
            System.out.println("10) Gozlenilen xeta: ElementNotInteractableException");
        }

        Thread.sleep(2000);
        driver.quit();
    }
}