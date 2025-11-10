//тест флоу заказа
package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import pages.MainPage;
import pages.OrderPage;
import testdata.OrderData;
import testdata.OrderEntryPoint;
import utils.DateUtils;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты заказа самоката")
public class OrderTest extends BaseTest {
//два набора тестовых данных
    private static Stream<Arguments> provideOrderData() {
        return Stream.of(
                Arguments.of(new OrderData(
                        "Тестодин",
                        "Альферович",
                        "МестоИзТеста",
                        "Сокольники",
                        "+79179179007",
                        DateUtils.getDateForOrder(),
                        "двое суток",
                        "black",
                        "Альферович"
                )),
                Arguments.of(new OrderData(
                        "Тестдва",
                        "Альферович",
                        "МестоИзТеста",
                        "Сокольники",
                        "+79179179006",
                        DateUtils.getFutureDate(4),
                        "двое суток",
                        "grey",
                        "АльферовичДва"
                ))
        );
    }

    private static Stream<Arguments> provideOrderDataWithEntryPoint() {
        return Stream.of(
                Arguments.of(OrderEntryPoint.TOP, new OrderData(
                        "Тестодин",
                        "Альферович",
                        "МестоИзТеста",
                        "Сокольники",
                        "+79179179007",
                        DateUtils.getDateForOrder(),
                        "двое суток",
                        "black",
                        "Альферович"
                )),
                Arguments.of(OrderEntryPoint.BOTTOM, new OrderData(
                        "Тестдва",
                        "Альферович",
                        "МестоИзТеста",
                        "Сокольники",
                        "+79179179006",
                        DateUtils.getFutureDate(4),
                        "двое суток",
                        "grey",
                        "АльферовичДва"
                ))
        );
    }
    @DisplayName("Позитивный сценарий заказа самоката")
    @ParameterizedTest(name = "Заказ с данными: {0}")
    @MethodSource("provideOrderData")
    public void testSuccessfulOrder(OrderData orderData) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // шаг 1: открыть главную страницу
        mainPage.open();

        // шаг 2: нажать верхнюю кнопку "Заказать"
        mainPage.clickTopOrderButton();

        // шаг 3: дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // шаг 4: заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();

        // шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(),
                orderData.getColor(),
                orderData.getComment()
        );

        // шаг 8: Нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // шаг 9: Дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // шаг 10: Проверить успешное создание заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Должна отображаться кнопка 'Посмотреть статус' в сообщении об успешном заказе");

        // Дополнительная проверка текста кнопки
        String buttonText = orderPage.getSuccessButtonText();
        assertEquals("Посмотреть статус", buttonText,
                "Текст кнопки должен быть 'Посмотреть статус'");
    }
    @DisplayName("Проверка заказа через разные точки входа")
    @ParameterizedTest(name = "Точка входа: {0}, данные: {1}")
    @MethodSource("provideOrderDataWithEntryPoint")
    public void testOrderWithDifferentEntryPoints(OrderEntryPoint entryPoint, OrderData orderData) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // шаг 1: Открыть главную страницу
        mainPage.open();
        // шаг 2: Нажать соответствующую кнопку заказа

        if (entryPoint == OrderEntryPoint.TOP) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // шаг 3: Дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // шаг 4: Заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();

        // шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(),
                orderData.getColor(),
                orderData.getComment()
        );

        // шаг 8: Нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // шаг 9: Дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // шаг 10: Проверить успешное создание заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Должна отображаться кнопка 'Посмотреть статус' для " + entryPoint.getDescription());

        // Проверка текста кнопки
        String buttonText = orderPage.getSuccessButtonText();
        assertEquals("Посмотреть статус", buttonText,
                "Текст кнопки должен быть 'Посмотреть статус' для " + entryPoint.getDescription());
    }

    @DisplayName("Проверка всех точек входа")
    @ParameterizedTest(name = "Точка входа: {0}")
    @EnumSource(OrderEntryPoint.class)
    public void testAllEntryPoints(OrderEntryPoint entryPoint) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // Используем тестовые данные
        OrderData orderData = new OrderData(
                "Тест",
                "Пользователев",
                "ул. Тестовая, д. 69",
                "Сокольники",
                "+79179179001",
                DateUtils.getDateForOrder(),
                "двое суток",
                "black",
                "АльферовичТри"
        );

        // шаг 1: Открыть главную страницу
        mainPage.open();

        // шаг 2: Нажать соответствующую кнопку заказа
        if (entryPoint == OrderEntryPoint.TOP) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // шаг 3: Дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // шаг 4: Заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();

        // шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(),
                orderData.getColor(),
                orderData.getComment()
        );

        // шаг 8: нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // шаг 9: дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // шаг 10: проверить успешное создание заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Должна отображаться кнопка 'Посмотреть статус' для " + entryPoint.getDescription());
    }
}