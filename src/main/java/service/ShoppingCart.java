package service;

import model.Food;

public class ShoppingCart {
    private final Food[] food;

    public ShoppingCart(Food[] food) {
        this.food = food;
    }

    //получить общую сумму товаров в корзине без скидки
    public double totalSumWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < food.length; i++) {
            total = total + food[i].sumWithoutDiscount();
        }
        return total;
    }

    //получить общую сумму товаров в корзине со скидкой
    public double totalSumWithDiscount() {
        double total = 0;
        for (int i = 0; i < food.length; i++) {
            total = total + food[i].sumWithDiscount();
        }
        return total;
    }

    //получить общую сумму товаров для вегетарианских товаров без скидки
    public double totalSumForVegetarianWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < food.length; i++) {
            if (food[i].isVegetarian()) {
                total = total + food[i].sumWithoutDiscount();
            }
        }
        return total;
    }
}
