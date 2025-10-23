package myKiosk.menu;

import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private List<Menu> menuList = new ArrayList<Menu>();

    private Menu burgerList = new Menu("Burger", new ArrayList<MenuItem>());
    private Menu drinkList = new Menu("Drink",new ArrayList<MenuItem>());
    private Menu sideList = new Menu("Side",new ArrayList<MenuItem>());

    public void setupBurgerList(){
        this.burgerList.menuItems.add(new MenuItem("ShackBurger", 6.9, "토마토, 양상추, 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("SmokeShack", 8.9, "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Cheeseburger", 6.9, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거"));
        this.burgerList.menuItems.add(new MenuItem("Hamburger", 5.4, "비프패티를 기반으로 야채가 들어간 기본버거"));
    }

    public void setupDrinkList(){
        this.drinkList.menuItems.add(new MenuItem("Lemonade", 4.8, "매장에서 직접 만드는 상큼한 레몬에이드"));
        this.drinkList.menuItems.add(new MenuItem("Iced Tea", 3.8, "직접 유기농 홍차를 우려낸 아이스 티"));
        this.drinkList.menuItems.add(new MenuItem("Shack Coffee", 3.9, "쉑 블렌드 원두를 사용한 밸런스 좋은 블랙 커피"));
    }

    public void setupSideList(){
        this.sideList.menuItems.add(new MenuItem("Pepper Fries", 7.5, "고소하고 진한 치즈 소스와 매콤한 체리페퍼를 듬뿍 올린 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Fries", 4.9, "바삭하고 담백한 크링클 컷 프라이"));
        this.sideList.menuItems.add(new MenuItem("Cheese Fries", 6.2, "고소하고 진한 치즈 소스를 듬뿍 올린 크링클 컷 프라이"));
    }

    public void setupMenu(){
        this.menuList.add(burgerList);
        this.menuList.add(drinkList);
        this.menuList.add(sideList);
    }

    public void setupMenuList() {
        setupBurgerList();
        setupDrinkList();
        setupSideList();
        setupMenu();
    }

    public List<Menu> getMenuList(){
        return this.menuList;
    }

    public List<MenuItem> getBurgerList(){
        System.out.println(burgerList.toString());
        return this.burgerList.menuItems;
    }

    public List<MenuItem> getDrinkList(){
        return this.drinkList.menuItems;
    }

    public List<MenuItem> getSideList(){
        return this.sideList.menuItems;
    }
}
