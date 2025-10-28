package myKiosk.cart;

import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    List<MenuItem> cart = new ArrayList<MenuItem>();

    // cart에 선택한 menuItem 추가
    public void addCart(MenuItem menuItem) {
        this.cart.add(menuItem);
    }

    // cart 초기화
    public void clearCart() {
        this.cart.clear();
    }

    // 게터
    public List<MenuItem> getCart() {
        return this.cart;
    }

    // cart가 비었는지 확인
    public boolean checkCartEmpty() {
        return this.cart.isEmpty();
    }

    // cart에 있는 menuItem 출력
    public void printCart() {
        double sumPrice = 0.0;
        System.out.println("\n[Orders]");
        for (MenuItem menuItem : cart) {
            System.out.printf("\n %-13s  | ￦%4.1f  | %s"
                    , menuItem.getName()
                    , menuItem.getPrice()
                    , menuItem.getDescription());
            sumPrice += menuItem.getPrice();
        }
        System.out.println("\n[Total]\n￦ " + sumPrice);
    }

    public void askAddToCart(int cartChoice, MenuItem selectedMenuItem) {
        if (cartChoice == 1) {
            addCart(selectedMenuItem);
        }
        else if (cartChoice == 2) {
            System.out.println("취소하였습니다.");
        }
    }
}
