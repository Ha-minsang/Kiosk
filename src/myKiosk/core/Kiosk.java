package myKiosk.core;

import myKiosk.cart.Cart;
import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;

import java.util.ArrayList;
import java.util.List;

public class Kiosk {
    InputManager<Integer> inputManager = new InputManager<Integer>();
    Cart cart = new Cart();
    MenuManager menuManager = new MenuManager(cart);


    public void start() {
        menuManager.setupMenuList();
        List<Menu> menus = menuManager.getMenuList();
        List<MenuItem> selectedCategory = new ArrayList<MenuItem>();  // 선택한 카테고리의 메뉴 리스트
        int mainMenuChoice = -1;                              // 메인 메뉴 선택시 입력 숫자
        int menuItemChoice = -1;                              // 주문할 메뉴 선택시 입력 숫자
        int cartChoice = -1;                                  // 장바구니 메뉴 선택시 입력 숫자
        double sumPrice = -1;                                 // 장바구니에 있는 메뉴 가격의 총 합
        boolean showOrderMenu = false;                        // Order Menu 노출 여부

        while (true) {
            // cart가 비었는지 확인
            showOrderMenu = cart.checkCartEmpty();

            // Main Menu 출력
            menuManager.printMainMenu();

            // cart에 담긴것이 있는 경우 Order Menu 출력
            menuManager.printOrderMenu(showOrderMenu);

            // 0. 종료 출력
            System.out.println("\n0. 종료     |");

            // 메뉴 선택 입력
            mainMenuChoice = inputManager.selectMainMenu(showOrderMenu);

            // 0. 종료를 선택하면 키오스크 종료
            if (mainMenuChoice == 0)
                break;

            // 4. Order 메뉴 진행
            if (mainMenuChoice == 4) {
                menuManager.selectOrderMenu(sumPrice);
                continue;
            }

            // 5. 장바구니 초기화
            if (mainMenuChoice == 5) {
                System.out.println("장바구니를 초기화 합니다.");
                cart.clearCart();
                continue;
            }

            // 1~3 선택시 해당 카테고리의 menuItem 출력
            // 1.Burger 2.Drink 3.Side
            while (true) {
                selectedCategory = (List<MenuItem>) menuManager.selectCategory(mainMenuChoice);
                menuManager.printMenuItems(selectedCategory);
                System.out.println("0.   뒤로가기");

                // 주문할 menuItem 입력
                System.out.print("\n주문하실 메뉴를 선택해주세요: ");
                menuItemChoice = inputManager.inputMenuNumber(selectedCategory.size());

                // 0. 뒤로가기
                if (menuItemChoice == 0) {
                    break;
                }

                // cart 추가 여부 확인
                MenuItem selectedMenuItem = selectedCategory.get(menuItemChoice - 1);
                System.out.print("선택하신 메뉴 입니다." +
                        "\n이름: " + selectedMenuItem.getName() +
                        "\n가격: ￦" + selectedMenuItem.getPrice() +
                        "\n장바구니에 추가 하시겠습니까?" +
                        "\n 1.Yes    2.No" +
                        "\n 숫자를 입력해주세요: ");
                cartChoice = inputManager.inputMenuNumber(2);
                cart.askAddToCart(cartChoice, selectedMenuItem);
            }
        }
    }
}
