package praktikum;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverBeforeAfterEach;
import utils.EnvConfig;
import pageObject.MainPage;

import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AccordionTest {
    @RegisterExtension
    private final DriverBeforeAfterEach extension = new DriverBeforeAfterEach();

    static Stream<Arguments> accordionDataProvider() {
        return Stream.of(
                Arguments.of("Сколько это стоит? И как оплатить?", "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of("Хочу сразу несколько самокатов! Так можно?", "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of("Как рассчитывается время аренды?", "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of("Можно ли заказать самокат прямо на сегодня?", "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of("Можно ли продлить заказ или вернуть самокат раньше?", "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of("Вы привозите зарядку вместе с самокатом?", "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of("Можно ли отменить заказ?", "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of("Я жизу за МКАДом, привезёте?", "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
        );
    }

    @ParameterizedTest
    @MethodSource("accordionDataProvider")
    void testAccordionContent(String question, String answer) {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.closeCookie();
        driver.manage().window().maximize();

        // Ждём и кликаем на вопрос
        WebDriverWait wait = new WebDriverWait(driver, EnvConfig.EXPLICIT_TIMEOUT);
        WebElement questionElement = wait.until(
                (WebDriver d) -> d.findElement(By.xpath(String.format("//*[contains(text(), '%s')]", question)))
        );
        questionElement.click();


        // Ищем и ждём появления ответа
        WebElement answerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(String.format("//*[contains(text(), '%s')]", answer))
        ));

        // Проверяем, что текст ответа полностью соответствует ожидаемому
        assertEquals(answer, answerElement.getText(),
                "Текст ответа не соответствует ожидаемому для вопроса: " + question);
    }
}
