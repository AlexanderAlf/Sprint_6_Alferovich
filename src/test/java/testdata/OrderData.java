package testdata;

public class OrderData {
    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String rentalPeriod;
    private final String color;
    private final String comment;

    public OrderData(String name, String surname, String address, String metro,
                     String phone, String date, String rentalPeriod, String color, String comment) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
    }

    // Геттеры
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
    public String getMetro() { return metro; }
    public String getPhone() { return phone; }
    public String getDate() { return date; }
    public String getRentalPeriod() { return rentalPeriod; }
    public String getColor() { return color; }
    public String getComment() { return comment; }

    @Override
    public String toString() {
        return String.format("Order: %s %s (%s)", name, surname, color);
    }
}