//это основной тест вопросов о важном
package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.MainPage;
import testdata.QuestionAnswerData;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты раздела 'Вопросы о важном'")
public class FAQTest extends BaseTest {

    private static Stream<Arguments> provideQuestionAnswerData() {
        return Stream.of(
                Arguments.of(new QuestionAnswerData(0,
                        "Сутки — 400 рублей. Оплата курьеру — наличными или картой.")),
                Arguments.of(new QuestionAnswerData(1,
                        "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.")),
                Arguments.of(new QuestionAnswerData(2,
                        "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.")),
                Arguments.of(new QuestionAnswerData(3,
                        "Только начиная с завтрашнего дня. Но скоро станем расторопнее.")),
                Arguments.of(new QuestionAnswerData(4,
                        "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.")),
                Arguments.of(new QuestionAnswerData(5,
                        "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.")),
                Arguments.of(new QuestionAnswerData(6,
                        "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.")),
                Arguments.of(new QuestionAnswerData(7,
                        "Да, обязательно. Всем самокатов! И Москве, и Московской области."))
        );
    }

    @DisplayName("Проверка текста ответов в разделе 'Вопросы о важном'")
    @ParameterizedTest(name = "Тест вопроса #{0}")
    @MethodSource("provideQuestionAnswerData")
    public void testFAQAnswerText(QuestionAnswerData data) {
        MainPage mainPage = new MainPage(driver);

        // Шаг 1: Открыть главную страницу
        mainPage.open();

        // Шаг 2: Пролистать до раздела с вопросами
        mainPage.scrollToQuestionsSection();

        // Шаг 3: Кликнуть на вопрос
        mainPage.clickQuestion(data.getQuestionIndex());

        // Шаг 4: Проверить, что ответ отображается
        assertTrue(mainPage.isAnswerDisplayed(data.getQuestionIndex()),
                "Ответ должен отображаться после клика на вопрос");

        // Шаг 5: Проверить текст ответа
        String actualAnswer = mainPage.getAnswerText(data.getQuestionIndex());
        assertEquals(data.getExpectedAnswer(), actualAnswer,
                "Текст ответа должен соответствовать ожидаемому");
    }
}