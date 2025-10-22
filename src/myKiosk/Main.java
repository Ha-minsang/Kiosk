package myKiosk;

import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu = 1;
        List<MenuItem> menuItems = new ArrayList<>();
        String[] menuNames = {"ShackBurger", "SmokeShack", "Cheeseburger", "Hamburger"};
        double[] menuPrices = {6.9, 8.9, 6.9, 5.4};
        String[] menuDescription = {"토마토, 양상추, 쉑소스가 토핑된 치즈버거", "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"
                , "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거", "비프패티를 기반으로 야채가 들어간 기본버거"};

        for (int i = 0; i < menuNames.length; i++) {
            menuItems.add(new MenuItem(menuNames[i], menuPrices[i], menuDescription[i]));
        }

        while (menu != 0) {
            for (int i = 0; i < menuNames.length; i++) {
                System.out.println(menuItems.get(i).printMenu(i));
            }
            System.out.print("0. 종료   | 종료\n원하시는 메뉴를 선택해주세요: ");
            menu = sc.nextInt();
            if (menu == 1) {
                System.out.println("6,900원 입니다.");
            } else if (menu == 2) {
                System.out.println("8,900원 입니다.");
            } else if (menu == 3) {
                System.out.println("6,900원 입니다.");
            } else if (menu == 4) {
                System.out.println("5,400원 입니다.");
            }
        }
        System.out.println("키오스크를 종료 합니다.");
    }
}
