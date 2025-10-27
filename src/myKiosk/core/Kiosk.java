package myKiosk.core;

import myKiosk.cart.Cart;
import myKiosk.customer.CustomerType;
import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;

import java.util.stream.IntStream;
import java.util.ArrayList;
import java.util.List;

public class Kiosk {
    InputManager inputManager = new InputManager();
    MenuManager menuManager = new MenuManager();
    Cart cart = new Cart();

    public void start() {
        menuManager.setupMenuList();
        List<MenuItem> burger = menuManager.getBurgerList();  // Burger 메뉴 리스트
        List<MenuItem> drink = menuManager.getDrinkList();    // Drink 메뉴 리스트
        List<MenuItem> side = menuManager.getSideList();      // Side 메뉴 리스트
        List<Menu> menus = menuManager.getMenuList();
        List<MenuItem> selectedCategory = new ArrayList<MenuItem>();  // 선택한 카테고리의 메뉴 리스트
        List<MenuItem> cartList = new ArrayList<MenuItem>();  // 장바구니
        int mainMenuChoice = -1;                              // 메인 메뉴 선택시 입력 숫자
        int menuItemChoice = -1;                              // 주문할 메뉴 선택시 입력 숫자
        int orderChoice = -1;                                 // 결제 여부 선택시 입력 숫자
        int cartChoice = -1;                                  // 장바구니 메뉴 선택시 입력 숫자
        int customerTypeChoice = -1;                          // 할인 유형 선택시 입력 숫자
        double discountRate = 0.0;                            // 할인율
        double sumPrice = -1;                                 // 장바구니에 있는 메뉴 가격의 총 합
        boolean showOrderMenu = false;                        // Order Menu 노출 여부

        while (true) {
            // cartList를 get 해오고 값이 있는 경우 OrderMenu 출력
            cartList = cart.getCart();
            showOrderMenu = (cartList.isEmpty()) ? false : true;

            // Main Menu 출력
            System.out.println("[Main Menu]");
            for (int i = 0; i < menus.size(); i++) {
                System.out.println(i + 1 + ". " + menus.get(i).getCategoryName());
            }

            // cart에 담긴것이 있는 경우 Order Menu 출력
            if (showOrderMenu) {
                System.out.println("""
                        [Order Menu]
                        4. Orders  | 장바구니를 확인 후 주문합니다.
                        5. Cancel  | 진행중인 주문을 취소합니다.
                        0. 종료     |
                        """);
            }

            // 메뉴 선택 입력
            System.out.print("메뉴를 선택해주세요: ");
            if (showOrderMenu) {
                // Order Menu 출력시 최대 입력 가능 값 5
                mainMenuChoice = inputManager.selectMenu(5);
            } else {
                // Order Menu 미출력시 최대 입력 가능 값 3
                mainMenuChoice = inputManager.selectMenu(3);
            }

            // 선택한 Category에 맞는 List를 불러와 출력
            if (mainMenuChoice == 1) {
                selectedCategory = burger;
            } else if (mainMenuChoice == 2) {
                selectedCategory = drink;
            } else if (mainMenuChoice == 3) {
                selectedCategory = side;
            } else if (mainMenuChoice == 4) {
                System.out.print("아래와 같이 주문하시겠습니까?\n"
                        + "\n[Orders]");
                for (int i = 0; i < cartList.size(); i++) {
                    System.out.printf("\n %-13s  | ￦%4.1f  | %s"
                            , cartList.get(i).getName()
                            , cartList.get(i).getPrice()
                            , cartList.get(i).getDescription());
                    sumPrice += cartList.get(i).getPrice();
                }
                System.out.println("\n[Total]\n￦ " + sumPrice);
                System.out.println("\n 1.Yes    2.No");
                orderChoice = inputManager.selectMenu(2);
                if (orderChoice == 1) {
                    System.out.print("할인 유형을 선택해주세요: ");
                    int i = 1;
                    for (CustomerType customer : CustomerType.values()) {
                        System.out.println(i + ". " + customer.getTypeName());
                        i++;
                    }
                    customerTypeChoice = inputManager.selectMenu(4);
                    for (CustomerType customer : CustomerType.values()) {
                        if (customer.getTypeNumber() == customerTypeChoice) {
                            discountRate = customer.getDiscount();
                        }
                    }
                    System.out.println("할인이 적용 되었습니다. 최종 금액 확인 후 결제를 진행해주세요.");
                    System.out.println("[Total]\n￦ " + (sumPrice * (1 - discountRate)));
                    cart.clearCart();
                    continue;
                } else if (orderChoice == 2) {
                    System.out.println("취소하였습니다.");
                    continue;
                }

            } else if (mainMenuChoice == 5) {
                System.out.println("장바구니를 초기화 합니다.");
                cart.clearCart();
                continue;
            } else if (mainMenuChoice == 0) {
                break;
            }
            System.out.printf("[  %8s  ]", menus.get(mainMenuChoice - 1).getCategoryName() + " MENU");

            // for문 활용 (기존코드)
            for (int i = 0; i < selectedCategory.size(); i++) {
                System.out.printf("\n%-2d. %-13s  | ￦%4.1f  | %s",
                        i + 1,
                        selectedCategory.get(i).getName(),
                        selectedCategory.get(i).getPrice(),
                        selectedCategory.get(i).getDescription());
            }

           // IntStream 활용 (변경 후 코드)
//            List<MenuItem> finalSelectedCategory = selectedCategory;
//            IntStream.range(0, selectedCategory.size())
//            .forEach(i -> {
//                System.out.printf("\n%-2d. %-13s  | ￦%4.1f  | %s",
//                        i + 1,
//                        finalSelectedCategory.get(i).getName(),
//                        finalSelectedCategory.get(i).getPrice(),
//                        finalSelectedCategory.get(i).getDescription());
//            });




            System.out.println("0. 뒤로가기");
            System.out.print("\n주문하실 메뉴를 선택해주세요: ");
            menuItemChoice = inputManager.selectMenu(selectedCategory.size());
            MenuItem selectedMenuItem = selectedCategory.get(menuItemChoice - 1);

            System.out.print("선택하신 메뉴 입니다." +
                    "\n이름: " + selectedMenuItem.getName() +
                    "\n가격: ￦" + selectedMenuItem.getPrice() +
                    "\n장바구니에 추가 하시겠습니까?" +
                    "\n 1.Yes    2.No" +
                    "\n 숫자를 입력해주세요: ");

            cartChoice = inputManager.selectMenu(2);

            if (cartChoice == 1) {
                System.out.println(selectedMenuItem.getName() + "가 장바구니에 추가되었습니다.");
                cart.addCart(selectedMenuItem);
            } else if (cartChoice == 2) {
                continue;
            }
        }
    }
}
