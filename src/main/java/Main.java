import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Food[] food = {
                new Apple(10, 50, Colour.RED),
                new Apple(8, 60, Colour.GREEN),
                new Meat(5, 100)
        };
        ShoppingCart shoppingCart = new ShoppingCart(food);

        System.out.println("Общая сумма товаров без скидки = " + shoppingCart.totalSumWithoutDiscount());
        System.out.println("Общая сумма товаров со скидки = " + shoppingCart.totalSumWithDiscount());
        System.out.println("Сумма всех вегетарианских продуктов без скидки. = " + shoppingCart.totalSumForVegetarianWithoutDiscount());
    }
}
