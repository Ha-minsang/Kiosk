package myKiosk.customer;

public class CustomerTypeManager {

    // customerType 출력
    public void printCustomerType() {
        System.out.print("\n할인 유형을 선택해주세요: \n");
        int i = 1;
        for (CustomerType customer : CustomerType.values()) {
            System.out.println(i + ". " + customer.getTypeName());
            i++;
        }
    }

    public void discount(int customerTypeChoice, double sumPrice) {
        double discountRate = 0.0;
        for (CustomerType customer : CustomerType.values()) {
            if (customer.getTypeNumber() == customerTypeChoice) {
                discountRate = customer.getDiscount();
            }
        }
        System.out.println("할인이 적용 되었습니다. 최종 금액 확인 후 결제를 진행해주세요.");
        // 소수점 2자리까지 표시
        System.out.println("[Total]\n￦ " + Math.ceil((sumPrice * (1 - discountRate)) * 100) / 100);
    }
}
