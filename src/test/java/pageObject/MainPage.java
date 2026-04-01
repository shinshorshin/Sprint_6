package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.EnvConfig;

public class MainPage {
    // Поле "Введите номер заказа"
    protected final By orderIdField = By.cssSelector(".Input_Input__1iN_Z");
    // Кнопка "Go!"
    protected final By goButton = By.cssSelector(".Header_Button__28dPO");
    // Кнопка "Статус заказа"
    protected final By orderStatusButton = By.cssSelector(".Header_Link__1TAG7");
    // Кнопка принятия куки
    protected final By closeCookie = By.cssSelector(".App_CookieButton__3cvqF");
    // Кнопка "Заказать" в шапке
    protected final By orderButtomOnTop = By.xpath("//*[contains(@class, 'Button_Button__ra12g') and contains(text(), 'Заказать')]");
    // Кнопка "Заказать" на странице
    protected final By orderNext = By.xpath("//*[contains(@class, 'Button_Middle__1CSJM') and contains(text(), 'Заказать')]");

    private final WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public StatusPage clickOnGoButton() {
        driver.findElement(goButton).click();
        return new StatusPage(driver);
    }

    public void enterOrderId(String orderId) {
        driver.findElement(orderIdField).sendKeys(orderId);
    }

    public void waitForOrderField() {
        new WebDriverWait(driver, EnvConfig.EXPLICIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(orderIdField));
    }

    public void clickOnOrderStatus() {
        driver.findElement(orderStatusButton).click();
    }

    public void open() {
        driver.get(EnvConfig.BASE_URL);
    }

    public void closeCookie() {
        driver.findElement(closeCookie).click();
    }

    public void orderBottomOnTop(){
        driver.findElement(orderButtomOnTop).click();
    }

    public void orderNext() { driver.findElement(orderNext).click(); }


}