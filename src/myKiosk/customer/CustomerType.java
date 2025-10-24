package myKiosk.customer;

public enum CustomerType {
    EMPLOYEE(1, 0.3, "임직원"),
    SOLDER(2, 0.1, "군인"),
    STUDENT(3, 0.05, "학생"),
    NORMAL(4, 0, "해당 없음");

    final int typeNumber;       // 입력값에 따라 불러오기 위한 넘버링
    final double discount;      // 할인율
    final String typeName;      // 출력되는 이름

    CustomerType(int typeNumber, double discount,  String typeName) {
        this.typeNumber = typeNumber;
        this.discount = discount;
        this.typeName = typeName;
    }

    // 넘버링 숫자 게터
    public int getTypeNumber() {
        return typeNumber;
    }

    // 할인율 게터
    public double getDiscount() {
        return discount;
    }

    // 출력 이름 게터
    public String getTypeName() {
        return typeName;
    }

}
