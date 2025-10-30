package myKiosk.menu;

public class MenuItem {
    String name;
    double price;
    String description;

    public MenuItem(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // name 게터
    public String getName() {
        return name;
    }

    // price 게터
    public double getPrice() {
        return price;
    }

    // description 게터
    public String getDescription() {
        return description;
    }
}