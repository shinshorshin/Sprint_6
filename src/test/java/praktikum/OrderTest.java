package praktikum;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import utils.DriverBeforeAfterEach;
import pageObject.MainPage;
import pageObject.OrderPage;

import static utils.DateUtils.calculateDeliveryDate;

public class OrderTest {

    @RegisterExtension
    private final DriverBeforeAfterEach extension = new DriverBeforeAfterEach();

    @ParameterizedTest
    @CsvSource({
            "TOP, Аннино, сегодня, сутки, серый",
            "page, Комсомольская, завтра, двое суток, черный",
            "TOP, Пионерская, через неделю, трое суток, оба"
    })
    public void orderFromMainPage(String buttonPosition, String metroStation, String dateOption, String rentalPeriod, String colorOption) throws InterruptedException {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);
        var orderPage = new OrderPage(driver);
        Actions actions = new Actions(driver);

        mainPage.open();
        mainPage.closeCookie();

        // Выбираем какую кнопку нажать
        if ("TOP".equals(buttonPosition)) {
            mainPage.orderBottomOnTop();  // кнопка вверху
        } else {
            mainPage.orderNext();        // кнопка внизу
        }

        orderPage.enterFirstName("Сергей");
        orderPage.enterSurName("Шоршин");
        orderPage.enterAddress("улица Газопровод 4а");
        orderPage.enterMetro(metroStation);
        orderPage.enterNumber("+79998887766");
        orderPage.clickBottomNext();

        // Рассчитываем дату в зависимости от параметра
        String deliveryDate = calculateDeliveryDate(dateOption);
        orderPage.enterDateDelivery(deliveryDate);
        actions.sendKeys(Keys.ESCAPE).perform();

        orderPage.choseRentalPeriod(rentalPeriod);
        orderPage.choseColor(colorOption);
        orderPage.enterComment("comment");
        orderPage.clickBottomOrder();
        orderPage.clickBottomYes();
        orderPage.isOrderConfirmText();
    }
}