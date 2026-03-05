package ru.samokat.yandex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonPage {
    protected WebDriver driver;

    // Ссылка на главную страницу Яндекса
    private static final String URL_YANDEX_MAIN = "https://dzen.ru/?yredirect=true";

    // Константа задержки
    private static final int DEFAULT_DURATION_SECONDS = 30;

    public CommonPage(WebDriver driver) {
        this.driver = driver;
    }

    // Метод получения главной страницы Яндекса
    public String getMainYandexURL() {
        return URL_YANDEX_MAIN;
    }

    // Метод скролла страницы
    public void scrollPageToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // Метод, определяющий видимость элемента
    public WebElement getVisibleElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_DURATION_SECONDS));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Метод, определяющий, содержит ли текущая страница нужный URL
    public void waitUntilPageHasNeededURL(String url) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_DURATION_SECONDS));
        wait.until(ExpectedConditions.urlContains(url));
    }
}
