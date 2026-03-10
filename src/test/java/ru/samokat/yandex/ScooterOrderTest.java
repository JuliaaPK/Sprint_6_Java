package ru.samokat.yandex;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import ru.samokat.yandex.pages.AboutRentPage;
import ru.samokat.yandex.pages.MainPage;
import ru.samokat.yandex.pages.OrderPage;
import ru.samokat.yandex.parameterized.OrderParameterized;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScooterOrderTest extends CommonTest {

    @ParameterizedTest
    @ArgumentsSource(OrderParameterized.class)
    public void successAuthorizationTest(int orderButton,
                                         String name,
                                         String surname,
                                         String address,
                                         String station,
                                         String phone,
                                         String date,
                                         int rentInterval,
                                         String color,
                                         String comment,
                                         String expectedResult) {
        OrderPage orderPage = new OrderPage(driver);
        AboutRentPage aboutRent = new AboutRentPage(driver);
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        mainPage.clickOnCookieButton();
        mainPage.clickOrderButtonByPosition(orderButton);
        orderPage.waitUntilNameIsVisible();
        orderPage.fillFullForm(name, surname, address, station, phone);
        aboutRent.waitUntilDateIsVisible();
        aboutRent.fillFullRentForm(date, rentInterval, color, comment);
        aboutRent.clickOnYesButton();
        aboutRent.waitUntilWatchStatusIsEnable();

        String actualText = aboutRent.getTextOfStatusButton();

        assertEquals(expectedResult, actualText);
    }
}