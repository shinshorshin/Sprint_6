package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Имя
    private final By firstNameInput = By.xpath("//input[@placeholder='* Имя']");
    // Фамилия
    private final By surNameInput = By.xpath("//input[@placeholder='* Фамилия']");
    // Адрес
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    // Метро
    private final By metroInput = By.xpath("//input[@placeholder='* Станция метро']");
    // Телефон
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "далее"
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // Локаторы для даты и периода аренды
    // Дата доставки
    private final By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    // Поле выбора периода
    private final By rentalPeriodDropdown = By.className("Dropdown-control");
    // Выпадающий список периода
    private final By rentalPeriodOption = By.xpath("//div[@class='Dropdown-option']");

    // Цвет черный самоката
    private final By colorBlack = By.id("black");
    // Цвет серый самоката
    private final By colorGrey = By.id("grey");
    // поле комментарий
    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    // кнопка "Заказать"
    private final By orderButton = By.xpath("//button[contains(@class, 'Button_Middle__1CSJM') and text()='Заказать']");
    // кнопка "Да"
    private final By confirmButton = By.xpath("//button[contains(@class, 'Button_Middle__1CSJM') and text()='Да']");
    // модальное окно "Заказ оформлен"
    private final By orderConfirmText = By.xpath("//div[contains(@class, 'Order_ModalHeader__3FDaJ') and text()='Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.elementToBeClickable(firstNameInput)).sendKeys(firstName);
    }

    public void enterSurName(String surName) {
        driver.findElement(surNameInput).sendKeys(surName);
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void enterMetro(String metroStation) {
        WebElement metro = driver.findElement(metroInput);
        metro.click();
        metro.sendKeys(metroStation);

        // Ждем появления выпадающего списка и выбираем нужную станцию
        WebElement station = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class, 'Order_Text__2broi') and contains(text(), '" + metroStation + "')]")));
        station.click();
    }

    public void enterNumber(String number) {
        driver.findElement(phoneInput).sendKeys(number);
    }

    public void clickBottomNext() {
        driver.findElement(nextButton).click();
    }

    public void enterDateDelivery(String date) {
        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(dateInput));
        dateField.sendKeys(date);
    }

    public void choseRentalPeriod(String period) {
        // Ждем, пока выпадающий список станет кликабельным
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropdown));
        dropdown.click();

        // Ждем появления опций и выбираем нужную
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(rentalPeriodOption));

        // Ищем опцию с нужным текстом
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='Dropdown-option' and contains(text(), '" + period + "')]")));
        option.click();
    }

    public void choseColor(String colorOption) {
        switch (colorOption) {
            case "черный":
                WebElement blackCheckbox = wait.until(ExpectedConditions.elementToBeClickable(colorBlack));
                if (!blackCheckbox.isSelected()) {
                    blackCheckbox.click();
                }
                break;
            case "серый":
                WebElement greyCheckbox = wait.until(ExpectedConditions.elementToBeClickable(colorGrey));
                if (!greyCheckbox.isSelected()) {
                    greyCheckbox.click();
                }
                break;
            case "оба":
                WebElement black = wait.until(ExpectedConditions.elementToBeClickable(colorBlack));
                WebElement grey = wait.until(ExpectedConditions.elementToBeClickable(colorGrey));
                if (!black.isSelected()) {
                    black.click();
                }
                if (!grey.isSelected()) {
                    grey.click();
                }
                break;
            default:
                System.out.println("Неизвестный вариант цвета: " + colorOption);
        }
    }

    public void enterComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickBottomOrder() {
        driver.findElement(orderButton).click();
    }

    public void clickBottomYes() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public void isOrderConfirmText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmText)).isDisplayed();
    }
}