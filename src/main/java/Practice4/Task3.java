package Practice4;

import java.util.Objects;

/*
 * Взята программа Lab2Menu из ЛР3 (стоимость заказа в интернет-магазине).
 * Предметная область: товары интернет-магазина.
 * Product - обычный товар, стоимость = цена * количество.
 * DiscountProduct - товар по акции, стоимость уменьшается на процент скидки.
 * WeightProduct - весовой товар, цена указана за кг, стоимость = цена * вес.
 * Цена в рублях, вес в кг.
 *
 * Инкапсуляция: поля private, доступ через геттеры, значения проверяются в конструкторе.
 * Наследование: DiscountProduct и WeightProduct наследуют от Product название, цену и общие методы.
 * Переопределение: в наследниках заново написаны getCost(), toString(), equals(), hashCode().
 * Полиморфизм: в корзине (массив Product) лежат разные товары, и getCost() вызывается у каждого свой.
 * Чтобы добавить новый вид товара, достаточно написать еще один наследник Product.
 */
public class Task3 {

    public static void main(String[] args) {
        Product product = new DiscountProduct("Наушники", 3500, 2, 15);
        System.out.println("Переменная типа Product: " + product);
        System.out.printf("Стоимость = %.2f руб.%n", product.getCost());
        System.out.println();

        Product[] cart = {
                new Product("Клавиатура", 2490, 1),
                product,
                new Product("Кабель USB-C", 390, 3),
                new WeightProduct("Кофе в зернах", 1800, 0.75)
        };
        double total = 0;
        for (int i = 0; i < cart.length; i++) {
            System.out.println(cart[i]);
            System.out.printf("Стоимость = %.2f руб.%n", cart[i].getCost());
            total += cart[i].getCost();
        }
        System.out.printf("Итого по корзине = %.2f руб.%n", total);
        System.out.println();

        Product d1 = new DiscountProduct("Наушники", 3500, 2, 15);
        Product d2 = new DiscountProduct("Наушники", 3500, 2, 20);
        Product p1 = new Product("Наушники", 3500, 2);
        System.out.println("product.equals(d1): " + product.equals(d1));
        System.out.println("product.equals(d2): " + product.equals(d2));
        System.out.println("product.equals(p1): " + product.equals(p1));
        System.out.println("hashCode product = " + product.hashCode() + ", d1 = " + d1.hashCode());
        System.out.println();

        try {
            Product bad = new DiscountProduct("Мышь", 900, 1, 120);
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

class Product {

    private String name;
    private double price;
    private int count;

    public Product(String name, double price, int count) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Не указано название товара");
        }
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        if (count < 1) {
            throw new IllegalArgumentException("Количество должно быть не меньше 1");
        }
        this.name = name;
        this.price = price;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getCount() {
        return count;
    }

    public double getCost() {
        return price * count;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name=" + name + ", price=" + price + ", count=" + count + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.price, price) == 0
                && count == product.count
                && name.equals(product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, count);
    }
}

class DiscountProduct extends Product {

    private double discount;

    public DiscountProduct(String name, double price, int count, double discount) {
        super(name, price, count);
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
    public String toString() {
        return "DiscountProduct{name=" + getName() + ", price=" + getPrice() + ", count=" + getCount()
                + ", discount=" + discount + "%}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        DiscountProduct that = (DiscountProduct) o;
        return Double.compare(that.discount, discount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), discount);
    }
}

class WeightProduct extends Product {

    private double weight;

    // количество у весового товара всегда 1, цена указана за кг
    public WeightProduct(String name, double pricePerKg, double weight) {
        super(name, pricePerKg, 1);
        if (weight <= 0) {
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
    public String toString() {
        return "WeightProduct{name=" + getName() + ", pricePerKg=" + getPrice() + ", weight=" + weight + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        WeightProduct that = (WeightProduct) o;
        return Double.compare(that.weight, weight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weight);
    }
}
