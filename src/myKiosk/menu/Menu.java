package myKiosk.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    List<MenuItem> menuItems;
    String categoryName;
    public Menu(String categoryName, List<MenuItem> menuItems) {
        this.categoryName = categoryName;
        this.menuItems = menuItems;
    }

    // categoryName 게터
    public String getCategoryName(){
        return categoryName;
    }
}
