package model;

public class Meat extends Food implements Discountable {
    public Meat(int amount, double price) {
        super(amount, price, false); // isVegetarian = false для мяса
    }

    @Override
    public double getDiscount() {
        return 0.0;
    }
}