package myKiosk.cart;

import myKiosk.core.InputManager;
import myKiosk.core.PrintManager;
import myKiosk.customer.CustomerTypeManager;
import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    InputManager inputManager = new InputManager();
    CustomerTypeManager customerTypeManager = new CustomerTypeManager();
    List<CartItem> cart = new ArrayList<CartItem>();
    PrintManager printManager = new PrintManager();

    // cart에 선택한 menuItem 추가
    public void addCart(CartItem menuItem) {
        this.cart.add(menuItem);
    }

    // cart 초기화
    public void clearCart() {
        this.cart.clear();
    }

    // 게터
    public List<CartItem> getCart() {
        return this.cart;
    }

    // cart가 비었는지 확인
    public boolean checkCartEmpty() {
        return this.cart.isEmpty();
    }

    public double sumCartPrice() {
        double sumPrice = 0.0;
        for (CartItem menuItem : cart) {
            sumPrice += (menuItem.getPrice()) * (menuItem.getQuantity());
        }
        return Math.ceil(sumPrice * 10) / 10;
    }

    public void askAddToCart(int cartChoice, CartItem selectedMenuItem) {
        boolean addToCart = true;
        for (CartItem menuItem : cart) {
            if(menuItem.getName().equals(selectedMenuItem.getName())) {
                menuItem.setQuantity(menuItem.getQuantity() + 1);
                addToCart = false;
            }
        }
        if(addToCart) {
            addCart(selectedMenuItem);
        }
        System.out.println("\n장바구니에 " + selectedMenuItem.getName() + "가 추가되었습니다.\n");

    }

    public void selectCartMenu() {
        while (true) {
            if (cart.isEmpty()) {
                System.out.println("장바구니에 상품이 없습니다.\n");
                break;
            }
            double sumPrice = sumCartPrice();
            printCart(sumPrice);
            System.out.print("1. 주문하기   2. 품목 삭제하기\n0. 뒤로가기\n입력: ");
            int cartChoice = 0;
            cartChoice = inputManager.inputMenuNumber(0, 2);
            if (cartChoice == 0) {
                break;
            } else if (cartChoice == 1) {
                orderCart();
                break;
            } else if (cartChoice == 2) {
                while (true) {
                    if (cart.isEmpty()) {
                        break;
                    }
                    sumPrice = sumCartPrice();
                    printCart(sumPrice);
                    System.out.print("삭제하실 품목의 번호를 입력해주세요.\n0. 뒤로가기\n입력: ");
                    int deleteChoice = inputManager.inputMenuNumber(0, cart.size());
                    if (deleteChoice == 0) {
                        break;
                    }
                    deleteCart(deleteChoice);
                }
            }
        }
    }

    // cart에 담긴 menuItem 주문
    public void orderCart() {
        System.out.print("아래와 같이 주문하시겠습니까?");
        double sumPrice = sumCartPrice();
        printCart(sumPrice);
        System.out.print("\n1.Yes    2.No\n" +
                "0. 뒤로가기\n입력: ");

        int orderChoice = inputManager.inputMenuNumber(0, 2);
        if (orderChoice == 1) {
            customerTypeManager.printCustomerType();
            int customerTypeChoice = inputManager.inputMenuNumber(1, 4);
            customerTypeManager.discount(customerTypeChoice, sumPrice);
            clearCart();
        } else if (orderChoice == 2) {
            System.out.println("취소하였습니다.");
        }
    }


    public void deleteCart(int inputNumber) {
        if (cart.get(inputNumber-1).getQuantity() == 1) {
            cart.remove(inputNumber - 1);
        } else {
            cart.get(inputNumber - 1).setQuantity(cart.get(inputNumber-1).getQuantity()-1);
        }

        // 과제에서 stream으로 코딩하라 해서 코딩후 주석처리함
//        cart.stream()
//                .filter(menuItem -> menuItem.equals(cart.get(inputNumber-1)))
//                .forEach(menuItem -> {
//                    cart.remove(inputNumber-1);
//                });
    }

    // cart에 있는 menuItem 출력
    public void printCart(double sumPrice) {
        if (cart.isEmpty()) {
            System.out.println("장바구니에 상품이 없습니다.");
            return;
        }
        int i = 1;
        System.out.println("\n[Orders]");
        for (CartItem menuItem : getCart()) {
            System.out.printf("%-2d. %-13s  | ￦%4.1f  | %4d%1s\n",
                    i,
                    menuItem.getName(),
                    menuItem.getPrice(),
                    menuItem.getQuantity(),
                    "개");
            i++;
        }
        System.out.println("\n[Total]\n￦ " + sumPrice);
    }
}
