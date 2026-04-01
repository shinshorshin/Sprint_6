package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import utils.DriverBeforeAfterEach;
import pageObject.MainPage;

public class InvalidOrderTest {
    @RegisterExtension
    private final DriverBeforeAfterEach extension = new DriverBeforeAfterEach();

    @Test
    public void openMainPage() throws Exception {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.closeCookie();
        mainPage.clickOnOrderStatus();
        mainPage.waitForOrderField();

        String invalidOrderId = "a123";
        mainPage.enterOrderId(invalidOrderId);

        var statusPage = mainPage.clickOnGoButton();
        statusPage.checkNotFoundImage();
    }
}