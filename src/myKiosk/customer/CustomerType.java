package myKiosk.customer;

public enum CustomerType {
    EMPLOYEE(1, 0.3, "임직원"),
    SOLDER(2, 0.1, "군인"),
    STUDENT(3, 0.05, "학생"),
    NORMAL(4, 0, "해당 없음");

    final int typeNumber;
    final double discount;
    final String typeName;

    CustomerType(int typeNumber, double discount,  String typeName) {
        this.typeNumber = typeNumber;
        this.discount = discount;
        this.typeName = typeName;
    }

    public int getTypeNumber() {
        return typeNumber;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTypeName() {
        return typeName;
    }

}
