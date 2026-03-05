package ru.samokat.yandex;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import ru.samokat.yandex.pages.MainPage;
import ru.samokat.yandex.parameterized.MainPageParameterized;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListOfImportantQuestionTest extends CommonTest {

    @ParameterizedTest
    @ArgumentsSource(MainPageParameterized.class)
    public void checkTextListOfImportantQuestionTest(int itemNumber, String textOfItem) {
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        String textOfElement = mainPage.getElementTextOfDropDownList(itemNumber);

        assertEquals(textOfItem, textOfElement);
    }
}