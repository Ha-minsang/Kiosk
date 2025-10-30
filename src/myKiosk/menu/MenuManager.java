package myKiosk.menu;

import myKiosk.cart.Cart;
import myKiosk.cart.CartItem;
import myKiosk.core.InputManager;
import myKiosk.core.PrintManager;
import myKiosk.customer.CustomerTypeManager;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class MenuManager {
    private final Cart cart;
    private final PrintManager printManager;
    public MenuManager(Cart cart, PrintManager printManager) {
        this.cart = cart;
        this.printManager = printManager;
    }

    CustomerTypeManager customerTypeManager = new CustomerTypeManager();
    InputManager<Integer> inputManager = new InputManager<Integer>();
    private final List<Menu> menuList = new ArrayList<Menu>();
    private final Menu burgerList = new Menu("Burger", new ArrayList<MenuItem>());    // Burger 메뉴들이 들어간 리스트
    private final Menu drinkList = new Menu("Drink", new ArrayList<MenuItem>());       // Drink 메뉴들이 들어간 리스트
    private final Menu sideList = new Menu("Side", new ArrayList<MenuItem>());         // Side 메뉴들이 들어간 리스트

    // Burger 메뉴들을 burgerList에 추가
    public void setupBurgerList() {
        this.burgerList.menuItems.add(new MenuItem("ShackBurger", 6.9, "토마토, 양상추, 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("SmokeShack", 8.9, "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Cheeseburger", 6.9, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Hamburger", 5.4, "비프패티를 기반으로 야채가 들어간 기본버거"));
    }

    // Drink 메뉴들을 drinkList에 추가
    public void setupDrinkList() {
        this.drinkList.menuItems.add(new MenuItem("Lemonade", 4.8, "매장에서 직접 만드는 상큼한 레몬에이드"));
        this.drinkList.menuItems.add(new MenuItem("Iced Tea", 3.8, "직접 유기농 홍차를 우려낸 아이스 티"));
        this.drinkList.menuItems.add(new MenuItem("Shack Coffee", 3.9, "쉑 블렌드 원두를 사용한 밸런스 좋은 블랙 커피"));
    }

    // Side 메뉴들을 sideList에 추가
    public void setupSideList() {
        this.sideList.menuItems.add(new MenuItem("Pepper Fries", 7.5, "고소하고 진한 치즈 소스와 매콤한 체리페퍼를 듬뿍 올린 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Fries", 4.9, "바삭하고 담백한 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Cheese Fries", 6.2, "고소하고 진한 치즈 소스를 듬뿍 올린 크링클 컷 프라이"));
    }

    // burgerList, drinkList, sideList를 menuList에 추가
    public void setupMenu() {
        this.menuList.add(burgerList);
        this.menuList.add(drinkList);
        this.menuList.add(sideList);
    }

    // menuList에 메뉴들을 세팅
    public void setupMenuList() {
        setupBurgerList();
        setupDrinkList();
        setupSideList();
        setupMenu();
    }

    // menuList 게터
    public List<Menu> getMenuList() {
        return this.menuList;
    }

    // 메뉴 선택
    public int selectMainMenu(boolean skipOrderMenu) {
        System.out.print("메뉴를 선택해주세요: ");
        if (skipOrderMenu) {
            // Order Menu 출력시 최대 입력 가능 값 5
            return inputManager.inputMenuNumber(0, 3);
        } else {
            // Order Menu 미출력시 최대 입력 가능 값 3
            return inputManager.inputMenuNumber(0, 5);
        }
    }

    // 선택한 카테고리에 따른 리스트 반환
    public List<MenuItem> selectCategory(int mainMenuChoice) {
        if (mainMenuChoice == 1) {
            return burgerList.menuItems;
        } else if (mainMenuChoice == 2) {
            return drinkList.menuItems;
        } else if (mainMenuChoice == 3) {
            return sideList.menuItems;
        } else {
            throw new InputMismatchException("오류! 입력될수 없는 값입니다: " + mainMenuChoice);
        }
    }

    // 선택한 카테고리에 따른 실행
    public void selectCategory(List<MenuItem> selectedCategory, int mainMenuChoice) {
        while (true) {
            if (!(mainMenuChoice == 1 || mainMenuChoice == 2 || mainMenuChoice == 3)) {
                throw new InputMismatchException("오류! 입력될수 없는 값입니다: " + mainMenuChoice);
            }

            // 해당 카테고리의 menuItem 출력
            // 1.Burger 2.Drink 3.Side
            selectedCategory = selectCategory(mainMenuChoice);
            printManager.printMenuItems(mainMenuChoice, selectedCategory, menuList);
            System.out.println("\n0 . 뒤로가기");

            // 주문할 menuItem 번호 입력
            System.out.print("\n주문하실 메뉴를 선택해주세요: ");
            int menuItemChoice = inputManager.inputMenuNumber(0, selectedCategory.size());

            // 0. 뒤로가기
            if (menuItemChoice == 0) {
                break;
            }

            // menuItem 선택시 cart 추가 여부 확인
            CartItem selectedMenuItem = new CartItem(selectedCategory.get(menuItemChoice - 1));
            printManager.printSelectedMenuItem(selectedMenuItem);
            int cartChoice = inputManager.inputMenuNumber(0, 2);

            // 1. cart에 추가
            if (cartChoice == 1) {
                cart.addCart(selectedMenuItem);
            }

            // '0. 뒤로가기' 또는 '2. 취소' 선택시 메뉴 선택으로 되돌아감
        }
    }
}
