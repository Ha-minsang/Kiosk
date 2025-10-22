package myKiosk.core;

import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kiosk {
    Scanner sc = new Scanner(System.in);
    List<MenuItem> menuItems;
    public Kiosk(List<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }

    public void start(String[] menuNames, double[] menuPrices, String[] menuDescription) {
        int menu = 1;
        for (int i = 0; i < menuNames.length; i++) {
            menuItems.add(new MenuItem(menuNames[i], menuPrices[i], menuDescription[i]));
        }

        while (menu != 0) {
            for (int i = 0; i < menuNames.length; i++) {
                System.out.println(menuItems.get(i).printMenu(i));
            }
            System.out.print("0. 종료   | 종료\n원하시는 메뉴를 선택해주세요: ");
            menu = sc.nextInt();
            try {
                System.out.println(menuItems.get(menu - 1).printChoice());
            } catch (IndexOutOfBoundsException e) {
                System.out.println("화면에 표시된 메뉴중 선택하여 주세요.");
            }
            }
        System.out.println("키오스크를 종료 합니다.");

    }
}
