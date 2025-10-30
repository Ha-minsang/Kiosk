package myKiosk.cart;

import myKiosk.menu.MenuItem;

import java.util.List;

public class CartItem extends MenuItem {
    private int quantity;

    // 장바구니에 담기는 menuItem은 수량 값이 별도로 필요하여 생성
    public CartItem(MenuItem menuItem) {
        super(menuItem.getName(), menuItem.getPrice(), menuItem.getDescription());
        this.quantity = 1;
    }

    // 수량 게터
    public int getQuantity() {
        return quantity;
    }

    // 수량 세터
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // 수량 증가
    public void increaseQuantity() {
        this.quantity++;
    }
}


