package myKiosk.core;

import myKiosk.cart.Cart;
import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;

import java.util.ArrayList;
import java.util.List;

public class Kiosk {
    private InputManager<Integer> inputManager = new InputManager<Integer>();
    private Cart cart = new Cart();
    private PrintManager printManager =  new PrintManager();
    private MenuManager menuManager = new MenuManager(cart, printManager);

    private List<MenuItem> selectedCategory = new ArrayList<MenuItem>(); // 선택한 카테고리의 메뉴 리스트
    private int mainMenuChoice = -1;                                     // 메인 메뉴 선택시 입력 숫자
    private boolean skipOrderMenu = true;                                // Order Menu 노출 여부

    public void start() {
        // menuManager에서 menuItem들 추가 및 menuList 세팅
        menuManager.setupMenuList();

        // menuList 받아와 menus에 덮어쓰기
        List<Menu> menus = menuManager.getMenuList();



        //키오스크 실행
        System.out.println("키오스크를 실행합니다.");

        while (true) {
            // cart가 비었는지 확인, 비었다면 skipOrderMenu를 true로 변경
            skipOrderMenu = cart.checkCartEmpty();

            // Main Menu 출력
            printManager.printMainMenu(menus);

            // cart에 담긴것이 있는 경우 Order Menu 출력
            printManager.printOrderMenu(skipOrderMenu);

            // 0. 종료 출력
            System.out.println("0. 종료");

            // 메뉴 선택 입력
            mainMenuChoice = menuManager.selectMainMenu(skipOrderMenu);

            // 0. 종료를 선택하면 키오스크 종료
            if (mainMenuChoice == 0) {
                break;
            }

            // 4. Order 메뉴 진행
            if (mainMenuChoice == 4) {
                cart.selectCartMenu();
                continue;
            }

            // 5. 장바구니 초기화
            if (mainMenuChoice == 5) {
                System.out.println("장바구니를 초기화 합니다.");
                cart.clearCart();
                continue;
            }

            // 1~3 카테고리 선택시 menuItem을 선택해 cart에 담는 메서드 실행
            menuManager.selectCategory(selectedCategory, mainMenuChoice);
        }

        // 반복문이 종료되면 키오스크 종료
        System.out.println("키오스크를 종료합니다.");
    }
}
