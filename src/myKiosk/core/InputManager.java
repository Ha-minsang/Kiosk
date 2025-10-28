package myKiosk.core;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputManager<T> {
    Scanner sc = new Scanner(System.in);

    public int inputMenuNumber(int maximumInput) {
        while (true) {
            try {
                int input = sc.nextInt();
                if(0 <= input && input <= maximumInput) {
                    return input;
                } else {
                    throw new InputMismatchException();
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("잘못된 입력입니다\n화면에 표시된 메뉴중 다시 선택해주세요: ");
            }
        }
    }

    // 메뉴 선택
    public int selectMainMenu(boolean showOrderMenu) {
        System.out.print("메뉴를 선택해주세요: ");
        if (showOrderMenu) {
            // Order Menu 출력시 최대 입력 가능 값 5
            return inputMenuNumber(5);
        } else {
            // Order Menu 미출력시 최대 입력 가능 값 3
            return inputMenuNumber(3);
        }
    }
}
