package myKiosk.core;

import myKiosk.cart.Cart;
import myKiosk.menu.Menu;
import myKiosk.menu.MenuItem;
import myKiosk.menu.MenuManager;

import java.util.List;

public class PrintManager {

    // MainMenu 출력
    public void printMainMenu(List<Menu> menus) {
        System.out.println("[Main Menu]");
        for (int i = 0; i < menus.size(); i++) {
            System.out.println(i + 1 + ". " + menus.get(i).getCategoryName());
        }
    }

    // OrderMenu 출력
    public void printOrderMenu(boolean showOrderMenu) {
        if (!showOrderMenu) {
            System.out.print("""
                    [Order Menu]
                    4. Orders  | 장바구니를 확인 후 주문합니다.
                    5. Cancel  | 진행중인 주문을 취소합니다.
                    """);
        }
    }

    // menuItems 출력
    public void printMenuItems(int mainMenuChoice, List<MenuItem> selectedCategory, List<Menu> menus) {
        System.out.printf("[  %8s  ]", (menus.get(mainMenuChoice-1).getCategoryName()) + " MENU");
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

    // 선택한 메뉴 아이템 출력
    public void printSelectedMenuItem(MenuItem selectedMenuItem) {
        System.out.print("선택하신 메뉴 입니다." +
                "\n이름: " + selectedMenuItem.getName() +
                "\n가격: ￦" + selectedMenuItem.getPrice() +
                "\n장바구니에 추가 하시겠습니까?" +
                "\n 1.Yes    2.No" +
                "\n 0. 뒤로가기" +
                "\n 숫자를 입력해주세요: ");
    }

    // 할인된 금액 출력
    public void printDiscountPrice(double sumPrice) {
        System.out.println("할인이 적용 되었습니다. 최종 금액 확인 후 결제를 진행해주세요.");
        System.out.println("[Total]\n￦ " + sumPrice);
        System.out.println("\n처음 화면으로 돌아갑니다.\n");
    }
}
