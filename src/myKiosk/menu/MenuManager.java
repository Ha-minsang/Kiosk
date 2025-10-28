package myKiosk.menu;

import myKiosk.cart.Cart;
import myKiosk.core.InputManager;
import myKiosk.customer.CustomerTypeManager;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class MenuManager {
    private final Cart cart;

    public MenuManager(Cart cart) {
        this.cart = cart;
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

    // MainMenu 출력
    public void printMainMenu() {
        System.out.println("[Main Menu]");
        for (int i = 0; i < menuList.size(); i++) {
            System.out.println(i + 1 + ". " + menuList.get(i).getCategoryName());
        }
    }

    // OrderMenu 출력
    public void printOrderMenu(boolean showOrderMenu) {
        if (showOrderMenu) {
            System.out.println("""
                    [Order Menu]
                    4. Orders  | 장바구니를 확인 후 주문합니다.
                    5. Cancel  | 진행중인 주문을 취소합니다.
                    """);
        }
    }

    // menuItems 출력
    public void printMenuItems(List<MenuItem> selectedCategory) {
        System.out.printf("[  %8s  ]", (((Menu)selectedCategory).getCategoryName()) + " MENU");
        for (int i = 0; i < selectedCategory.size(); i++) {
            System.out.printf("\n%-2d. %-13s  | ￦%4.1f  | %s",
                    i + 1,
                    selectedCategory.get(i).getName(),
                    selectedCategory.get(i).getPrice(),
                    selectedCategory.get(i).getDescription());
        }
    }

    // IntStream 활용 (변경 후 코드 / 과제에 스트림으로 변환하여라고 기재되어있어 따로 코딩 후 주석 처리 함)
//            List<MenuItem> finalSelectedCategory = selectedCategory;
//            IntStream.range(0, selectedCategory.size())
//            .forEach(i -> {
//                System.out.printf("\n%-2d. %-13s  | ￦%4.1f  | %s",
//                        i + 1,
//                        finalSelectedCategory.get(i).getName(),
//                        finalSelectedCategory.get(i).getPrice(),
//                        finalSelectedCategory.get(i).getDescription());
//          });

    // 선택한 카테고리에 따른 리스트 반환
    public Menu selectCategory(int mainMenuChoice) {
        if (mainMenuChoice == 1) {
            return burgerList;
        } else if (mainMenuChoice == 2) {
            return drinkList;
        } else if (mainMenuChoice == 3) {
            return sideList;
        } else {
            throw new InputMismatchException("오류! 입력될수 없는 값입니다: " + mainMenuChoice);
        }
    }

    // Order Menu 진행
    public void selectOrderMenu(double sumPrice) {
        while (true) {
            System.out.print("아래와 같이 주문하시겠습니까?");
            cart.printCart();
            System.out.println("\n 1.Yes    2.No\n" +
                    "0. 뒤로가기\n입력: ");

            int orderChoice = inputManager.inputMenuNumber(2);
            if (orderChoice == 0) {
                break;
            }
            if (orderChoice == 1) {
                customerTypeManager.printCustomerType();
                int customerTypeChoice = inputManager.inputMenuNumber(4);
                customerTypeManager.discount(customerTypeChoice, sumPrice);
                cart.clearCart();
                break;
            } else if (orderChoice == 2) {
                System.out.println("취소하였습니다.");
            }
        }
    }
}
