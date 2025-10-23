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
        List<MenuItem> cartList = new ArrayList<MenuItem>();
        double sumPrice = 0;
        boolean showOrderMenu = false;
        int inputMenuNum = 0;

        while (true) {
            System.out.println("[Main Menu]");
            for (int i = 0; i < menus.size(); i++) {
                System.out.println(i + 1 + ". " + menus.get(i).getCategoryName());
            }

            if (showOrderMenu) {
                System.out.println("""
                        [Order Menu]
                        4. Orders  | 장바구니를 확인 후 주문합니다.
                        5. Cancel  | 진행중인 주문을 취소합니다.
                        0. 종료     |
                        """);
            }

            System.out.print("메뉴를 선택해주세요: ");
            if (showOrderMenu) {
                inputMenuNum = inputManager.selectMenu(5);
            } else {
                inputMenuNum = inputManager.selectMenu(3);
            }

            if (inputMenuNum == 1) {
                selectedCategory = burger;
            } else if (inputMenuNum == 2) {
                selectedCategory = drink;
            } else if (inputMenuNum == 3) {
                selectedCategory = side;
            } else if (inputMenuNum == 4) {
                System.out.print("아래와 같이 주문하시겠습니까?\n"
                        + "\n[Order Menu]");
                for (int i = 0; i < cartList.size(); i++) {
                    System.out.printf(" %-13s  | %4.1f  | %s"
                            , cartList.get(i).getName()
                            , cartList.get(i).getPrice()
                            , cartList.get(i).getDescription());
                }
                System.out.println("\n 1.Yes    2.No");
                int orderChoice = inputManager.selectMenu(2);
                if (orderChoice == 1) {
                    for (int i = 0; i < selectedCategory.size(); i++) {
                        sumPrice +=  cartList.get(i).getPrice();
                    }
                    System.out.println("총 금액은 " + sumPrice + "원 입니다.");
                }

            } else if (inputMenuNum == 5) {
                System.out.println("장바구니를 초기화 합니다.");
                cart.clearCart();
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
            cartList = cart.getCart();
            if (!(cartList.isEmpty())) {
                showOrderMenu = true;
            }
        }
    }
}
