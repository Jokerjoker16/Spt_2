package service;
import model.Food;

public class ShoppingCart {
    private final Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalWithoutDiscount() {
        double total = 0.0;
        for (Food item : items) {
            total += item.getAmount() * item.getPrice();
        }
        return total;
    }

    public double getTotalWithDiscount() {
        double total = 0.0;
        for (Food item : items) {
            double itemPrice = item.getAmount() * item.getPrice();
            double discountPercent = item.getDiscount();
            itemPrice -= itemPrice * discountPercent / 100.0;
            total += itemPrice;
        }
        return total;
    }

    public double getVegetarianTotalWithoutDiscount() {
        double total = 0.0;
        for (Food item : items) {
            if (item.isVegetarian()) {
                total += item.getAmount() * item.getPrice();
            }
        }
        return total;
    }
}