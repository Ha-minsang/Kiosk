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
}
