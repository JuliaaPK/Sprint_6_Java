package ru.samokat.yandex;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.samokat.yandex.pages.MainPage;
import ru.samokat.yandex.pages.OrderPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RedirectToPagesTest extends CommonTest {

    @Test
    public void clickOnLogoScooterRedirectToMainPageScooterTest() {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);
        mainPage.init();
        mainPage.clickOnTopButton();
        orderPage.waitUntilNameIsVisible();
        mainPage.clickOnScooterLogo();

        String actualText = mainPage.getTextAboutImportant();
        String expectedText = "Вопросы о важном";

        assertEquals(expectedText, actualText);
    }

    @Test
    public void clickOnYandexLogoRedirectToMainPageYandexTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        mainPage.clickOnYandexLogo();
        mainPage.switchTab(1);
        mainPage.waitUntilPageHasNeededURL(mainPage.getMainYandexURL());

        String actualPage = driver.getCurrentUrl();
        String expectedPage = mainPage.getMainYandexURL();

        assertEquals(expectedPage, actualPage);
    }

    @ParameterizedTest
    @ValueSource(strings = {"11"})
    public void pageOrderIsNotFoundWithNonExistentOrderTest(String orderNumber) {
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        mainPage.clickOrderStatus();
        mainPage.fillOrderStatusField(orderNumber);
        mainPage.clickOnButtonGO();

        assertTrue(mainPage.isOrderNotFound());
    }
}