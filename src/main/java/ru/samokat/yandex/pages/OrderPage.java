package ru.samokat.yandex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage extends CommonPage {

    // Локаторы полей формы
    // Поле "Имя"
    private By nameField = By.xpath(".//input[contains(@placeholder, 'Имя')]");

    // Поле "Фамилия"
    private By surnameField = By.xpath(".//input[contains(@placeholder, 'Фамилия')]");

    // Поле "Адрес"
    private By addressField = By.xpath(".//input[contains(@placeholder, '* Адрес: куда привезти заказ')]");

    // Поле "Станция метро"
    private By metroStationField = By.className("select-search__input");

    // Поле "Телефон"
    private By phoneNumberField = By
            .xpath(".//input[contains(@placeholder, '* Телефон: на него позвонит курьер')]");

    // Кнопка Далее
    private By buttonNext = By
            .xpath(".//button[contains(@class, 'Button_Button__ra12g Button_Middle__1CSJM')]");


    // Конструктор класса OrderPageScooter
    public OrderPage(WebDriver driver) {
        super(driver);
    }

    // Методы работы с полями
    // Метод на заполнение поля Имя
    public void fillNameField(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    // Метод заполнения поля Фамилия
    public void fillSurnameField(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    // Метод заполнения поля "Адрес"
    public void fillAddressField(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    // Метод заполнения поля "Станция метро"
    public void chooseMetroStationField(String station) {
        driver.findElement(metroStationField).click();
        driver.findElement(By.xpath(String.format(".//button[@value = %s]", station))).click();
    }

    // Метод заполнения поля "Телефон"
    public void fillPhoneNumberField(String phone) {
        driver.findElement(phoneNumberField).sendKeys(phone);
    }

    // Метод для клика по кнопке "Далее"
    public void clickOnButtonNext() {
        driver.findElement(buttonNext).click();
    }

    // Проверка доступности поля Имя на странице заполнения формы
    public void waitUntilNameIsVisible() {
        getVisibleElement(nameField);
    }

    // Метод заполнения формы данными
    public void fillFullForm(String name, String surname, String address, String station, String phone) {
        fillNameField(name);
        fillSurnameField(surname);
        fillAddressField(address);
        chooseMetroStationField(station);
        fillPhoneNumberField(phone);
        clickOnButtonNext();
    }
}
