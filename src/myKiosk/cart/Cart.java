package myKiosk.cart;

import myKiosk.core.InputManager;
import myKiosk.core.PrintManager;
import myKiosk.customer.CustomerTypeManager;
import myKiosk.menu.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    PrintManager printManager = new PrintManager();
    InputManager<Integer> inputManager = new InputManager<Integer>();
    CustomerTypeManager customerTypeManager = new CustomerTypeManager();
    List<CartItem> cart = new ArrayList<CartItem>();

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

    // cart에 담겨있는 상품들의 가격 총합 리턴
    public double sumCartPrice() {
        double sumPrice = 0.0;
        for (CartItem menuItem : cart) {
            sumPrice += (menuItem.getPrice()) * (menuItem.getQuantity());
        }
        return Math.ceil(sumPrice * 10) / 10; // 소수점 아래 한자리까지만 표시
    }

    // cart에 이미 해당 상품이 담겨있으면 수량 +1 / 없으면 addCart
    public void addCart(CartItem selectedMenuItem) {
        boolean isAddToCart = true;
        for (CartItem menuItem : cart) {
            if (isInCart(selectedMenuItem)) {
                menuItem.increaseQuantity();
                isAddToCart = false;
            }
        }
        if (isAddToCart) {
            cart.add(selectedMenuItem);
        }
        System.out.println("\n장바구니에 " + selectedMenuItem.getName() + "가 추가되었습니다.\n");
    }

    // 입력된 두  cartItem의 이름이 같은지 비교
    private boolean isSameName(CartItem selectedMenuItem, CartItem cartItem) {
        return cartItem.getName().equals(selectedMenuItem.getName());
    }

    // 입력된 cartItem이 cart에 이미 있는지 확인
    public boolean isInCart(CartItem selectedMenuItem) {
        for (CartItem cartItem : cart) {
            if (isSameName(selectedMenuItem, cartItem)) {
                return true;
            }
        }
        return false;
    }

    // cartMenu 출력 및 실행
    public void selectCartMenu() {
        while (true) {
            if (cart.isEmpty()) {
                System.out.println("장바구니에 상품이 없습니다.\n");
                break;
            }
            // cart에 있는 menuItem 가격의 총합
            double sumPrice = sumCartPrice();

            // cart 출력
            printCart(sumPrice);

            // 선택지 입력
            System.out.print("1. 주문하기   2. 품목 삭제하기\n0. 뒤로가기\n입력: ");
            int cartChoice = 0;
            cartChoice = inputManager.inputMenuNumber(0, 2);

            // 선택지에 따른 실행
            if (cartChoice == 0) { // 0. 뒤로가기
                break;
            } else if (cartChoice == 1) { // 1. 주문하기
                orderCart();
                break;
            } else if (cartChoice == 2) { // 2. 품목 삭제하기
                while (true) {
                    if (cart.isEmpty()) {
                        break;
                    }
                    sumPrice = sumCartPrice();
                    printCart(sumPrice);

                    // 삭제할 품목 번호 입력
                    System.out.print("삭제하실 품목의 번호를 입력해주세요.\n0. 뒤로가기\n입력: ");
                    int deleteChoice = inputManager.inputMenuNumber(0, cart.size());
                    if (deleteChoice == 0) { // 0. 뒤로가기
                        break;
                    }

                    // 입력한 번호의 품목 삭제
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

        // 선택지 입력 및 실행
        System.out.print("\n1.Yes    2.No\n" +
                "0. 뒤로가기\n입력: ");
        int orderChoice = inputManager.inputMenuNumber(0, 2);
        if (orderChoice == 1) { // 1. 주문하기
            // 할인 유형 선택
            customerTypeManager.printCustomerType();
            int customerTypeChoice = inputManager.inputMenuNumber(1, 4);

            // 할인된 가격 출력
            sumPrice = customerTypeManager.discount(customerTypeChoice, sumPrice);
            printManager.printDiscountPrice(sumPrice);

            // 카트 초기화
            clearCart();
        } else if (orderChoice == 2) { // 2. 취소
            System.out.println("취소하였습니다.");
        }
    }

    // cart에 있는 menuItem 삭제 기능
    public void deleteCart(int inputNumber) {
        if (cart.get(inputNumber - 1).getQuantity() == 1) { // 수량이 1개인 품목 삭제 시도시 해당 품목 삭제
            cart.remove(inputNumber - 1);
        } else { // 수량이 2개 이상인 품목 삭제 시도시 수량 -1개
            cart.get(inputNumber - 1).setQuantity(cart.get(inputNumber - 1).getQuantity() - 1);
        }
    }

//         과제에서 stream으로 코딩하라 해서 코딩후 주석처리함
//        cart.stream()
//                .filter(menuItem -> menuItem.equals(cart.get(inputNumber-1)))
//                .forEach(menuItem -> {
//                    if (cart.get(inputNumber - 1).getQuantity() == 1) {
//            cart.remove(inputNumber - 1);
//        } else {
//            cart.get(inputNumber - 1).setQuantity(cart.get(inputNumber - 1).getQuantity() - 1);
//        }
//                });

    // cart에 있는 menuItem 출력
    public void printCart(double sumPrice) {
        if (cart.isEmpty()) {
            System.out.println("장바구니에 상품이 없습니다.");
            return;
        }
        System.out.println("\n[Orders]");
        int i = 1; // 메뉴 넘버링을 위한 변수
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
