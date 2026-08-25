package az.abb.qa.tests;

import az.abb.qa.pages.DatePickerPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DatePickerTest extends BaseTest {

    @Test(priority = 1, description = "Tarix secimi")
    public void tarixSecimiTesti() {
        String gozlenilen = LocalDate.now().plusDays(7)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        DatePickerPage page = new DatePickerPage(driver);
        page.tarixYaz(gozlenilen);

        Assert.assertEquals(page.secilmisTarix(), gozlenilen, "Input-daki tarix duzgun deyil");
        Assert.assertEquals(page.tarixLabelMetni(), gozlenilen, "Sehifede gorunen tarix duzgun deyil");
    }

    @Test(priority = 2, description = "Tarix ve saat secimi")
    public void tarixSaatSecimiTesti() {
        String gozlenilen = LocalDate.now().plusDays(7).atTime(14, 30)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));

        DatePickerPage page = new DatePickerPage(driver);
        page.tarixSaatYaz(gozlenilen);

        Assert.assertEquals(page.secilmisTarixSaat(), gozlenilen, "Input-daki tarix-saat duzgun deyil");
        Assert.assertEquals(page.tarixSaatLabelMetni(), gozlenilen, "Sehifede gorunen tarix-saat duzgun deyil");
    }
}