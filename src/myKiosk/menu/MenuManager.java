package myKiosk.menu;

import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private final List<Menu> menuList = new ArrayList<Menu>();
    private final Menu burgerList = new Menu("Burger", new ArrayList<MenuItem>());    // Burger 메뉴들이 들어간 리스트
    private final Menu drinkList = new Menu("Drink",new ArrayList<MenuItem>());       // Drink 메뉴들이 들어간 리스트
    private final Menu sideList = new Menu("Side",new ArrayList<MenuItem>());         // Side 메뉴들이 들어간 리스트

    // Burger 메뉴들을 burgerList에 추가
    public void setupBurgerList(){
        this.burgerList.menuItems.add(new MenuItem("ShackBurger", 6.9, "토마토, 양상추, 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("SmokeShack", 8.9, "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Cheeseburger", 6.9, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Hamburger", 5.4, "비프패티를 기반으로 야채가 들어간 기본버거"));
    }

    // Drink 메뉴들을 drinkList에 추가
    public void setupDrinkList(){
        this.drinkList.menuItems.add(new MenuItem("Lemonade", 4.8, "매장에서 직접 만드는 상큼한 레몬에이드"));
        this.drinkList.menuItems.add(new MenuItem("Iced Tea", 3.8, "직접 유기농 홍차를 우려낸 아이스 티"));
        this.drinkList.menuItems.add(new MenuItem("Shack Coffee", 3.9, "쉑 블렌드 원두를 사용한 밸런스 좋은 블랙 커피"));
    }

    // Side 메뉴들을 sideList에 추가
    public void setupSideList(){
        this.sideList.menuItems.add(new MenuItem("Pepper Fries", 7.5, "고소하고 진한 치즈 소스와 매콤한 체리페퍼를 듬뿍 올린 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Fries", 4.9, "바삭하고 담백한 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Cheese Fries", 6.2, "고소하고 진한 치즈 소스를 듬뿍 올린 크링클 컷 프라이"));
    }

    // burgerList, drinkList, sideList를 menuList에 추가
    public void setupMenu(){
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
    public List<Menu> getMenuList(){
        return this.menuList;
    }

    // burgerList 게터
    public List<MenuItem> getBurgerList(){
        return this.burgerList.menuItems;
    }

    // drinkList 게터
    public List<MenuItem> getDrinkList(){
        return this.drinkList.menuItems;
    }

    // sideList 게터
    public List<MenuItem> getSideList(){
        return this.sideList.menuItems;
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
                        0. 종료     |
                        """);
        }
    }
}
