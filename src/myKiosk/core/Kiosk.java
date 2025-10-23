package myKiosk.core;

import myKiosk.cart.Cart;
import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;
import java.util.ArrayList;
import java.util.List;

public class Kiosk {
    InputManager inputManager = new InputManager();
    MenuManager menuManager = new MenuManager();
    Cart cart = new Cart();

    public void start() {
        menuManager.setupMenuList();
        List<MenuItem> burger = menuManager.getBurgerList();
        List<MenuItem> drink = menuManager.getDrinkList();
        List<MenuItem> side = menuManager.getSideList();
        List<Menu> menus = menuManager.getMenuList();
        List<MenuItem> selectedCategory = new ArrayList<>();

        while (true) {
            System.out.println("[Main Menu]");
            for (int i = 0; i < menus.size(); i++) {
                System.out.println(i + 1 + ". " + menus.get(i).getCategoryName());
            }

            System.out.print("메뉴를 선택해주세요: ");
            int inputMenuNum = inputManager.selectMenu(3);

            if (inputMenuNum == 1) {
                selectedCategory = burger;
            } else if (inputMenuNum == 2) {
                selectedCategory = drink;
            } else if (inputMenuNum == 3) {
                selectedCategory = side;
            } else if (inputMenuNum == 0) {
                break;
            }
            System.out.printf("[  %8s  ]",menus.get(inputMenuNum-1).getCategoryName() + " MENU");
            for (int i = 0; i < selectedCategory.size(); i++) {
                System.out.printf("\n%-2d. %-13s  | %4.1f  | %s"
                        , i + 1
                        , selectedCategory.get(i).getName()
                        , selectedCategory.get(i).getPrice()
                        , selectedCategory.get(i).getDescription());
            }
            System.out.print("\n주문하실 메뉴를 선택해주세요: ");
            int inputItemNum = inputManager.selectMenu(selectedCategory.size());
            MenuItem selectedItem = selectedCategory.get(inputItemNum - 1);
            System.out.print("선택하신 메뉴 입니다."
                    + "\n이름: " + selectedItem.getName()
                    + "\n가격: " + selectedItem.getPrice()
                    + "\n장바구니에 추가 하시겠습니까?"
                    + "\n 1.Yes    2.No"
                    +"\n 숫자를 입력해주세요: ");
            int cartChoice = inputManager.selectMenu(2);
            if (cartChoice == 1) {
                cart.addCart(selectedItem);
            } else if (cartChoice == 2) {
                continue;
            }
        }
    }
}
