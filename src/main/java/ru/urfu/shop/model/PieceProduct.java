package ru.urfu.shop.model;

public class PieceProduct extends Product {

    private int count;

    public PieceProduct(String name, Category category, double price, int count) {
        super(name, category, price);
        if (count < 1) {
            throw new IllegalArgumentException("Количество должно быть не меньше 1");
        }
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    @Override
    public double getCost() {
        return getPrice() * count;
    }

    @Override
    public String getDetails() {
        return "count=" + count;
    }
}
