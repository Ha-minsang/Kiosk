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

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String printMenu(int num) {
        return num+1 + ". " + name + "| W" + price + " | " + description;
    }

    public String printChoice() {
        return "Menu: " + name + "\nPrice: " + price + "\n" + description;
    }
}