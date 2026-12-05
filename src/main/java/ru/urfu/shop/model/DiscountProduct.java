package ru.urfu.shop.model;

public class DiscountProduct extends PieceProduct {

    private double discount;

    public DiscountProduct(String name, Category category, double price, int count, double discount) {
        super(name, category, price, count);
        if (discount < 0 || discount >= 100) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до 100%");
        }
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    @Override
    public double getCost() {
        return super.getCost() * (100 - discount) / 100;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", discount=" + discount + "%";
    }
}
