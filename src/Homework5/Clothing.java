package Homework5;

public class Clothing extends Product implements Discountable{
    private String size;
    private String material;

    public Clothing(String name, String code, double price, String size, String material) {
        super(name, code, price);
        this.size = size;
        this.material = material;
    }


    @Override
    public void discountItems() {
        double finalPrice;
        double discount = getPrice()*0.15;
        finalPrice=getPrice()-discount;
        System.out.println("Discount is : " + discount);
        System.out.println("Final price is : " + finalPrice);
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
