package myKiosk.core;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputManager<T> {
    Scanner sc = new Scanner(System.in);

    public int selectMenu(int maximumInput) {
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
}
