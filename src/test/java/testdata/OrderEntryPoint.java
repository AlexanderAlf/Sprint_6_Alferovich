package testdata;

public enum OrderEntryPoint {
    TOP("Верхняя кнопка заказа"),
    BOTTOM("Нижняя кнопка заказа");

    private final String description;

    OrderEntryPoint(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}