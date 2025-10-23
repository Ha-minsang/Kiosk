package myKiosk.core;

import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kiosk {
    InputManager inputManager = new InputManager();
    MenuManager menuManager = new MenuManager();

    public void start() {
        menuManager.setupMenuList();
        List<MenuItem> burger = menuManager.getBurgerList();
        List<MenuItem> drink = menuManager.getDrinkList();
        List<MenuItem> side = menuManager.getSideList();
        List<Menu> menus = menuManager.getMenuList();
        List<MenuItem> choiceMenu = new ArrayList<>();

        while (true) {
            System.out.println("[Main Menu]");
            for (int i = 0; i < menus.size(); i++) {
                System.out.println(i + 1 + ". " + menus.get(i).getCategoryName());
            }

            System.out.print("메뉴를 선택해주세요: ");
            int categoryChoice = inputManager.selectMenu(3);

            if (categoryChoice == 1) {
                choiceMenu = burger;
            } else if (categoryChoice == 2) {
                choiceMenu = drink;
            } else if (categoryChoice == 3) {
                choiceMenu = side;
            } else if (categoryChoice == 0) {
                break;
            }
            System.out.printf("[  %8s  ]",menus.get(categoryChoice-1).getCategoryName() + " MENU");
            for (int i = 0; i < choiceMenu.size(); i++) {
                System.out.printf("\n%-2d. %-13s  | %4.1f  | %s"
                        , i + 1
                        , choiceMenu.get(i).getName()
                        , choiceMenu.get(i).getPrice()
                        , choiceMenu.get(i).getDescription());
            }
            System.out.print("주문하실 메뉴를 선택해주세요: ");
            int menuChoice = inputManager.selectMenu(choiceMenu.size() + 1);
            System.out.println("선택하신 메뉴 입니다."
                    + "\n이름: " + choiceMenu.get(menuChoice).getName()
                    + "\n가격: " + choiceMenu.get(menuChoice).getPrice());
        }
    }
}
