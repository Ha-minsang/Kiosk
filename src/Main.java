import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu = 1;
        while (menu != 0) {

            System.out.print("""
                    [ SHAKESHACK MENU ]
                    1. ShackBurger   | W 6.9 | 토마토, 양상추, 쉑소스가 토핑된 치즈버거
                    2. SmokeShack    | W 8.9 | 베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거
                    3. Cheeseburger  | W 6.9 | 포테이토 번과 비프패티, 치즈가 토핑된 치즈버거
                    4. Hamburger     | W 5.4 | 비프패티를 기반으로 야채가 들어간 기본버거
                    0. 종료      | 종료
                    원하시는 메뉴를 선택해 주세요:\s""");
            menu = sc.nextInt();
            if (menu == 1) {
                System.out.println("6,900원 입니다.");
            } else if (menu == 2) {
                System.out.println("8,900원 입니다.");
            } else if (menu == 3) {
                System.out.println("6,900원 입니다.");
            } else if (menu == 4) {
                System.out.println("5,400원 입니다.");
            }

        }
    }
}