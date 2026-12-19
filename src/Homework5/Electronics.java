package Homework5;

public class Electronics extends Product implements Discountable{
    private int warrantyYears;

    public Electronics(String name, String code, double price, int warrantyYears) {
        super(name, code, price);
        this.warrantyYears = warrantyYears;
    }

    @Override
    public void discountItems() {
        double finalPrice;
        double discount = getPrice()*0.1;
        finalPrice=getPrice()-discount;
        System.out.println("Discount is : " + discount);
        System.out.println("Final price is : " + finalPrice);
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }
}
