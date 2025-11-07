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

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты заказа самоката")
public class OrderTest extends BaseTest {

    private static Stream<Arguments> provideOrderData() {
        return Stream.of(
                Arguments.of(new OrderData(
                        "Тестодин",
                        "Альферович",
                        "МестоИзТеста",
                        "Сокольники",
                        "+79179179007",
                        "08.11.2025",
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
                        "09.11.2025",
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
                        "08.11.2025",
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
                        "09.11.2025",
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

        // Шаг 1: Открыть главную страницу
        mainPage.open();

        // Шаг 2: Нажать верхнюю кнопку "Заказать"
        mainPage.clickTopOrderButton();

        // Шаг 3: Дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // Шаг 4: Заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // Шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // Шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();

        // Шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(), // Исправлено: передаем rentalPeriod вместо color
                orderData.getColor(),
                orderData.getComment()
        );

        // Шаг 8: Нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // Шаг 9: Дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // Шаг 10: Проверить успешное создание заказа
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

        // Шаг 1: Открыть главную страницу
        mainPage.open();

        // Шаг 2: Нажать соответствующую кнопку заказа
        if (entryPoint == OrderEntryPoint.TOP) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Шаг 3: Дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // Шаг 4: Заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // Шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // Шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();

        // Шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(), // Исправлено: передаем rentalPeriod вместо color
                orderData.getColor(),
                orderData.getComment()
        );
        // Шаг 8: Нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // Шаг 9: Дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // Шаг 10: Проверить успешное создание заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Должна отображаться кнопка 'Посмотреть статус' для точки входа: " + entryPoint);

        // Проверка текста кнопки
        String buttonText = orderPage.getSuccessButtonText();
        assertEquals("Посмотреть статус", buttonText,
                "Текст кнопки должен быть 'Посмотреть статус' для точки входа: " + entryPoint);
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
                "Пользователь",
                "ул. Тестовая, д. 69",
                "Сокольники",
                "+79179179001",
                "10.11.2025",
                "двое суток",
                "black",
                "АльферовичТри"
        );

        // Шаг 1: Открыть главную страницу
        mainPage.open();

        // Шаг 2: Нажать соответствующую кнопку заказа
        if (entryPoint == OrderEntryPoint.TOP) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Шаг 3: Дождаться открытия формы заказа
        orderPage.waitForOrderFormLoaded();

        // Шаг 4: Заполнить первую часть формы
        orderPage.fillFirstStep(
                orderData.getName(),
                orderData.getSurname(),
                orderData.getAddress(),
                orderData.getMetro(),
                orderData.getPhone()
        );

        // Шаг 5: Нажать "Далее" и перейти ко второму шагу
        orderPage.clickNextButton();

        // Шаг 6: Дождаться открытия второго экрана
        orderPage.waitForSecondStepLoaded();
        // Шаг 7: Заполнить вторую часть формы
        orderPage.fillSecondStep(
                orderData.getDate(),
                orderData.getRentalPeriod(), // Исправлено: передаем rentalPeriod вместо color
                orderData.getColor(),
                orderData.getComment()
        );

        // Шаг 8: Нажать кнопку "Заказать" на втором экране
        orderPage.clickOrderButton();

        // Шаг 9: Дождаться модального окна подтверждения и нажать "Да"
        orderPage.confirmOrder();

        // Шаг 10: Проверить успешное создание заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Должна отображаться кнопка 'Посмотреть статус' для точки входа: " + entryPoint);
    }
}