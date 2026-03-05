package ru.samokat.yandex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends CommonPage {
    // Ссылка на страницу Самоката
    private static final String URL_SCOOTER = "https://qa-scooter.praktikum-services.ru";

    // Локаторы
    // Логотип "Самокат"
    private By logoScooter = By.xpath(".//a[@class = 'Header_LogoScooter__3lsAR']");

    //Логотип Яндекс
    private By logoYandex = By.xpath(".//a[@class = 'Header_LogoYandex__3TSOI']");

    //Кнопка "Заказать" вверху страницы
    private By topButtonOrder = By
            .xpath(".//button[@class = 'Button_Button__ra12g']");

    //Кнопка "Заказать" снизу страницы
    private By bottomButtonOrder = By
            .xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");

    // Кнопка "Статус заказа"
    private By orderStatus = By.xpath(".//button[@class = 'Header_Link__1TAG7']");

    // Поле "Статус заказа"
     private By orderStatusfiled = By.xpath(".//input[@class = 'Input_Input__1iN_Z Header_Input__xIoUq']");

    // Кнопка "GO"
    private By buttonGO = By.xpath(".//button[@class = 'Button_Button__ra12g Header_Button__28dPO']");

    // Картинка "Такого заказа нет"
    private By orderNotFoundImg = By.xpath(".//img[@alt = 'Not found']");

    // Заголовок внизу страницы "Вопросы о важном"
    private By headerAboutImportant = By.xpath(".//div[text() = 'Вопросы о важном']");

    // Кнопка принять Cookie
    private By acceptCookie = By.xpath(".//button[@class = 'App_CookieButton__3cvqF']");

    // Шаблон для локатора пункта меню Вопросы о важном
    private String patternForImportantOption
            = ".//div[%d][@class = 'accordion__item']//div[@class = 'accordion__button']";

    // Шаблон для локатора текста в пункте меню Вопросы о важном
    private String patternForTextOfImportantOption
            = ".//div[%d][@class = 'accordion__item']//div[@class = 'accordion__panel']//p";

    //Конструктор класса "MainPageScooter"
    public MainPage(WebDriver driver) {
        super(driver);
    }

    // Методы
    // Метод перехода на главную страницу сайта
    public void init() {
        driver.get(URL_SCOOTER);
    }

    // Перейти на вкладку
    public void switchTab(int tabNumber) {
        Object[] windowHandles = driver.getWindowHandles().toArray();
        driver.switchTo().window((String) windowHandles[tabNumber]);
    }

    // Метод клика по логотипу Самокат
    public void clickOnScooterLogo() {
        driver.findElement(logoScooter).click();
    }

    // Метод клика по логотипу Яндекс
    public void clickOnYandexLogo() {
        driver.findElement(logoYandex).click();
    }

    // Метод клика по полю "Статус заказа"
    public void clickOrderStatus() {
        driver.findElement(orderStatus).click();
    }

    // Метод ввода в поле "Статус заказа" значения
    public void fillOrderStatusField(String orderNumber) {
        getVisibleElement(orderStatusfiled).sendKeys(orderNumber);
    }

    // Метод клика по кнопке "GO"
    public void clickOnButtonGO() {
        getVisibleElement(buttonGO).click();
    }

    // Метод получения элемента "Такого заказа нет"
    public boolean isOrderNotFound() {
        return getVisibleElement(orderNotFoundImg) != null;
    }

    // Метод получения текста элемента "Вопросы о важном"
    public String getTextAboutImportant() {
        scrollPageToElement(headerAboutImportant);
        return driver.findElement(headerAboutImportant).getText();
    }

    // Метод выбора и клика по кнопке "Заказать"
    public void clickOrderButtonByPosition(int numberButton) {
        if (numberButton == 1) {
            driver.findElement(topButtonOrder).click();
        } else {
            scrollPageToElement(bottomButtonOrder);
            driver.findElement(bottomButtonOrder).click();
        }
    }

    // Метод клика по кнопке "Заказать" вверху страницы
    public void clickOnTopButton() {
        clickOrderButtonByPosition(1);
    }

    // Метод получения текста из элемента выпадающего списка "Вопросы о важном"
    public String getElementTextOfDropDownList(int elementNumber) {
        scrollPageToElement(headerAboutImportant);
        getVisibleElement(By.xpath(String.format(patternForImportantOption, elementNumber))).click();
        return getVisibleElement(By.xpath(String.format(patternForTextOfImportantOption, elementNumber))).getText();
    }

    // Метод нажатия на кнопку Принять cookie
    public void clickOnCookieButton() {
        driver.findElement(acceptCookie).click();
    }
}
