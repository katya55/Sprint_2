package model;

public abstract class Food implements Discountable {
    protected int amount;
    protected double price;
    protected boolean isVegetarian;

    @Override
    public double getDiscount() {
        return 0;
    }

    //метод для получения суммы всех товаров со скидкой
    public double sumWithDiscount() {
        return sumWithoutDiscount() * ((100 - getDiscount()) / 100);
    }

    //метод для получения суммы всех товаров без скидки
    public double sumWithoutDiscount() {
        return amount * price;
    }

    //геттер для получения значения isVegetarian
    public boolean isVegetarian() {
        return isVegetarian;
    }
}
