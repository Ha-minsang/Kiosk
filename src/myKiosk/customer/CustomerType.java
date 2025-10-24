package myKiosk.customer;

public enum CustomerType {
    EMPLOYEE(0.3, "임직원"),
    SOLDER(0.1, "군인"),
    STUDENT(0.05, "학생"),
    NORMAL(0, "일반 고객");

    double discount;
    String typeName;

    CustomerType(double discount,  String typeName) {
        this.discount = discount;
        this.typeName = typeName;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTypeName() {
        return typeName;
    }

}
