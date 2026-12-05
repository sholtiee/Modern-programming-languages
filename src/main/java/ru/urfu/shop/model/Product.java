package ru.urfu.shop.model;

public abstract class Product implements Comparable<Product> {

    private String name;
    private Category category;
    private double price;

    public Product(String name, Category category, double price) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Не указано название товара");
        }
        if (category == null) {
            throw new IllegalArgumentException("Не указана категория товара");
        }
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // как считать стоимость, решает каждый вид товара сам
    public abstract double getCost();

    // параметры позиции, которых нет у других видов товара
    public abstract String getDetails();

    // товары сравниваются по стоимости позиции, при равной стоимости - по названию
    @Override
    public int compareTo(Product other) {
        int res = Double.compare(getCost(), other.getCost());
        if (res == 0) {
            res = name.compareTo(other.name);
        }
        return res;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name=" + name + ", category=" + category
                + ", price=" + price + ", " + getDetails() + "}";
    }
}
