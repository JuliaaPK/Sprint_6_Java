package ru.samokat.yandex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutRentPage extends CommonPage {

    // Локаторы
    // Поле заголовка "Про Аренду"
    private By aboutRentHeader = By.xpath(".//div[text() = 'Про аренду']");
    // Поле для выбора даты доставки заказа
    private By dateField = By.xpath(".//input[contains(@placeholder, '* Когда привезти самокат')]");

    // Поле "Срок аренды"
    private By rentalPeriodField = By.className("Dropdown-placeholder");

    // "Комментарий для курьера"
    private By commentField = By.xpath(".//input[contains(@placeholder, 'Комментарий для курьера')]");

    // Кнопка "Заказать" для страницы "Про Аренду"
    private By orderButton = By
            .xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Заказать']");

    // Кнопка "Да" в окне подтверждения заказа
    private By buttonYes = By.xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Да']");

    // Кнопка "Посмотреть статус" в окне успешного оформления заказа
    private By watchStatus = By.xpath(".//div[@class = 'Order_NextButton__1_rCA']/button");

    // Конструктор класса AboutRentPageScooter
    public AboutRentPage(WebDriver driver) {
        super(driver);
    }

    // Методы работы с полями
    // Метод на заполнение поля даты доставки
    public void fillDateField(String date) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(aboutRentHeader).click();
    }

    // Метод выбора интервала аренды
    public void chooseRentInterval(int interval) {
        driver.findElement(rentalPeriodField).click();
        driver.findElement(By.xpath(String.format(".//div[@class = 'Dropdown-menu']/div[%d]", interval))).click();
    }

    // Метод выбора цвета самоката
    public void chooseScooterColor(String idOfColor) {
        driver.findElement(By.xpath(String.format(".//input[@id = '%s']", idOfColor))).click();
    }

    // Метод заполнения поля Комментарий
    public void fillCommentField(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    // Нажатие на кнопку "Заказать"
    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    // Проверка доступности поля
    public void waitUntilDateIsVisible() {
        getVisibleElement(dateField);
    }

    // Метод на заполнение формы Аренды
    public void fillFullRentForm(String date, int interval, String idOfColor, String comment) {
        fillDateField(date);
        chooseRentInterval(interval);
        chooseScooterColor(idOfColor);
        fillCommentField(comment);
        clickOrderButton();
    }

    // Клик по кнопке "Да" в окне подтверждения заказа
    public void clickOnYesButton() {
        getVisibleElement(buttonYes).click();
    }

    // Проверка доступности кнопки "Посмотреть статус"
    public void waitUntilWatchStatusIsEnable() {
        driver.findElement(watchStatus).isEnabled();
    }

    // Текст кнопки Посмотреть статус
    public String getTextOfStatusButton() {
        return driver.findElement(watchStatus).getText();
    }
}
