package ru.urfu.shop.model;

public class WeightProduct extends Product {

    private double weight;

    // price здесь - цена за кг
    public WeightProduct(String name, Category category, double price, double weight) {
        super(name, category, price);
        if (weight <= 0 || Double.isNaN(weight) || Double.isInfinite(weight)) {
            throw new IllegalArgumentException("Вес должен быть больше нуля");
        }
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public double getCost() {
        return getPrice() * weight;
    }

    @Override
    public String getDetails() {
        return "weight=" + weight + " кг";
    }
}
