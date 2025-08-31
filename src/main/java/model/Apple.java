package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {
    private final String colour;

    public Apple(int amount, double price, String colour) {
        this.amount = amount;
        this.price = price;
        this.colour = colour;
        this.isVegetarian = true;
    }

    //метод для получения скидки, если яблоки красные
    @Override
    public double getDiscount() {
        if (colour.equals(Colour.red)) {
            return Discount.discountRed;
        } else {
            return 0;
        }
    }
}
