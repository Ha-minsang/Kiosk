package myKiosk;

import myKiosk.core.Kiosk;
import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<MenuItem> menuItems = new ArrayList<>();
        Kiosk kiosk = new Kiosk(menuItems);

        String[] menuNames = {"ShackBurger", "SmokeShack", "Cheeseburger", "Hamburger"};
        double[] menuPrices = {6.9, 8.9, 6.9, 5.4};
        String[] menuDescription = {"토마토, 양상추, 쉑소스가 토핑된 치즈버거", "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"
                , "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거", "비프패티를 기반으로 야채가 들어간 기본버거"};

        kiosk.start(menuNames, menuPrices, menuDescription);
    }
}
