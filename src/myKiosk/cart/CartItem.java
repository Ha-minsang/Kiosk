package myKiosk.cart;

import myKiosk.menu.MenuItem;

public class CartItem extends MenuItem {
    private int quantity;
    public CartItem(MenuItem menuItem, int quantity) {
        super(menuItem.getName(), menuItem.getPrice(), menuItem.getDescription());
        this.quantity = 1;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}


