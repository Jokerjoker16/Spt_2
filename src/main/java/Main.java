public class Main {
    public static void main(String[] args) {
        model.Meat meat = new model.Meat(5, 100.0);
        model.Apple redApples = new model.Apple(10, 50.0, model.constants.Colour.RED);
        model.Apple greenApples = new model.Apple(8, 60.0, model.constants.Colour.GREEN);

        model.Food[] products = {meat, redApples, greenApples};
        service.ShoppingCart cart = new service.ShoppingCart(products);

        System.out.println("Общая сумма без скидки: " + cart.getTotalWithoutDiscount() + " руб.");
        System.out.println("Общая сумма со скидкой: " + cart.getTotalWithDiscount() + " руб.");
        System.out.println("Сумма вегетарианских продуктов без скидки: " + cart.getVegetarianTotalWithoutDiscount() + " руб.");
    }
}
//t
//tt