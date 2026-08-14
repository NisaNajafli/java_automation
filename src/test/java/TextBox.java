import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBox {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://anarabbas.com/labs/auto-lab");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement menyu = driver.findElement(By.cssSelector("button[data-p='text']"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", menyu);
        menyu.click();

        WebElement ad = driver.findElement(By.id("fullName"));
        WebElement email = driver.findElement(By.id("userEmail"));
        WebElement sifre = driver.findElement(By.id("passField"));

        ad.sendKeys("Nisa Najafli");
        System.out.println("1) Ad: " + ad.getAttribute("value"));

        // clear() etmeden yazmaq
        ad.sendKeys(" Test");
        System.out.println("2) clear-siz: " + ad.getAttribute("value"));

        // clear() ile yazmaq
        ad.clear();
        ad.sendKeys("Nisa");
        System.out.println("3) clear-li: " + ad.getAttribute("value"));

        System.out.println("4) input getText(): [" + ad.getText() + "] ");
        System.out.println("4) input getAttribute(value): [" + ad.getAttribute("value") + "]");

        System.out.println("5) email placeholder: " + email.getAttribute("placeholder"));
        System.out.println("5) sifre type: " + sifre.getAttribute("type"));
        System.out.println("5) ad id: " + ad.getAttribute("id"));


        String testEmail = "nisa@test.az";
        email.clear();
        email.sendKeys(testEmail);
        System.out.println("6) Email: " + email.getAttribute("value"));


        sifre.clear();
        sifre.sendKeys("Pass123!");
        System.out.println("7) Sifre value: " + sifre.getAttribute("value"));


        ad.clear();
        ad.sendKeys("Nisa" + Keys.TAB);
        String fokus = driver.switchTo().activeElement().getAttribute("id");
        System.out.println("8) TAB-dan sonra fokus: " + fokus);

        // son herfi silir
        ad.clear();
        ad.sendKeys("Nisaa");
        ad.sendKeys(Keys.BACK_SPACE);
        System.out.println("9) BACK_SPACE sonra: " + ad.getAttribute("value"));


        email.sendKeys(Keys.ENTER);
        System.out.println("10) ENTER basildi, URL: " + driver.getCurrentUrl());

        System.out.println("11) ad gorunur? " + ad.isDisplayed());
        System.out.println("11) ad aktivdir? " + ad.isEnabled());

        Thread.sleep(2000);
        driver.quit();
    }
}