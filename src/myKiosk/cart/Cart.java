package myKiosk.cart;

import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    List<MenuItem> cart = new ArrayList<MenuItem>();

    public void addCart(MenuItem menuItem) {
        this.cart.add(menuItem);
    }

    public void clearCart(String name) {
        this.cart.clear();
    }

    public List<MenuItem> getCart() {
        return this.cart;
    }
}
