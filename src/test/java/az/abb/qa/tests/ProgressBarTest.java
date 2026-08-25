package az.abb.qa.tests;

import az.abb.qa.pages.ProgressBarPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProgressBarTest extends BaseTest {

    @Test(priority = 1, description = "Baslangic veziyyet")
    public void baslangicVeziyyetTesti() {
        ProgressBarPage page = new ProgressBarPage(driver);

        Assert.assertEquals(page.deyer(), 0, "Proqres 0-dan baslamir");
        Assert.assertEquals(page.deyerMetni(), "0%", "Baslangic metni duzgun deyil");
    }

    @Test(priority = 2, description = "Proqresin artmasi")
    public void proqresinArtmasiTesti() {
        ProgressBarPage page = new ProgressBarPage(driver);

        page.basla().deyeriGozle(30);

        int cari = page.deyer();
        Assert.assertTrue(cari >= 30 && cari <= 100, "Deyer gozlenilen araliqda deyil: " + cari);
    }

    @Test(priority = 3, description = "Dayandirma")
    public void dayandirmaTesti() {
        ProgressBarPage page = new ProgressBarPage(driver);

        page.basla().deyeriGozle(20).dayandir();
        int dondurulmus = page.deyer();

        Assert.assertFalse(page.deyerDeyisdi(dondurulmus, 3),
                "Dayandirilandan sonra deyer deyismeye davam etdi");
        Assert.assertEquals(page.deyer(), dondurulmus, "Deyer sabit qalmadi");
    }

    @Test(priority = 4, description = "Sifirlama")
    public void sifirlamaTesti() {
        ProgressBarPage page = new ProgressBarPage(driver);

        page.basla().deyeriGozle(20).sifirla();

        Assert.assertEquals(page.deyer(), 0, "Reset-den sonra deyer 0 deyil");
        Assert.assertEquals(page.deyerMetni(), "0%", "Reset-den sonra metn duzgun deyil");
    }
}
