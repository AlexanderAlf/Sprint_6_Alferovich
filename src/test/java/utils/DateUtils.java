package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static String getFutureDate(int daysToAdd) {
        LocalDate futureDate = LocalDate.now().plusDays(daysToAdd);
        return futureDate.format(FORMATTER);
    }

    public static String getNextWeekDate() {
        return getFutureDate(7);
    }

    public static String getDateForOrder() {
        // Возвращаем дату через 3 дня для заказа
        return getFutureDate(3);
    }
}