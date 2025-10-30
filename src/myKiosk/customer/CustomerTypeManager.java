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

    // 선택한 customerType에 따른 할인율 적용
    public double discount(int customerTypeChoice, double sumPrice) {
        double discountRate = 0.0;
        for (CustomerType customer : CustomerType.values()) {
            if (customer.getTypeNumber() == customerTypeChoice) {
                discountRate = customer.getDiscount();
            }
        }
        // 소수점 아래 2자리까지만 표기
        return Math.ceil((sumPrice * (1 - discountRate)) * 100) / 100;
    }
}
