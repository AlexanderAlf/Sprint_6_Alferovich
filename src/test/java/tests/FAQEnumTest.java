//это альтернативный вариант теста важных вопросов с enum, он не основной
package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import pages.MainPage;
import testdata.FAQ;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты FAQ с использованием Enum")
public class FAQEnumTest extends BaseTest {

    @DisplayName("Проверка ответов на вопросы FAQ")
    @ParameterizedTest(name = "Тест: {0}")
    @EnumSource(FAQ.class)
    public void testFAQWithEnum(FAQ faq) {
        MainPage mainPage = new MainPage(driver);

        // Открыть главную страницу
        mainPage.open();

        // Пролистать до раздела с вопросами
        mainPage.scrollToQuestionsSection();

        // Кликнуть на вопрос
        mainPage.clickQuestion(faq.getIndex());

        // Проверить, что ответ отображается
        assertTrue(mainPage.isAnswerDisplayed(faq.getIndex()),
                "Ответ должен отображаться после клика на вопрос");

        // Проверить текст ответа
        String actualAnswer = mainPage.getAnswerText(faq.getIndex());
        assertEquals(faq.getAnswer(), actualAnswer,
                "Текст ответа должен соответствовать ожидаемому");
    }
}