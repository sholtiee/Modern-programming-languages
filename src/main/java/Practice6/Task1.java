package Practice6;

import java.util.ArrayList;
import java.util.List;

/*
 * Продолжение проекта "интернет-магазин" из ЛР5.
 * У каждого товара теперь есть категория. Набор категорий в магазине известен заранее
 * и не меняется во время работы программы, поэтому категория сделана перечислением Category.
 * Если хранить категорию строкой, можно ошибиться в написании ("Продукты" и "продукты")
 * и товары попадут в разные группы. С enum такая ошибка не скомпилируется.
 */
public class Task1 {

    // сумма по товарам одной категории
    static double getCategoryTotal(List<Product> items, Category category) {
        double total = 0;
        for (Product p : items) {
            if (p.getCategory() == category) {
                total += p.getCost();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        cart.add(new DiscountProduct("Наушники", Category.ELECTRONICS, 3500, 2, 15));
        cart.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 3));
        cart.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 0.75));
        cart.add(new WeightProduct("Сыр", Category.FOOD, 950, 0.4));
        cart.add(new PieceProduct("Коврик для мыши", Category.ACCESSORIES, 690, 2));

        System.out.println("Корзина:");
        for (Product p : cart) {
            System.out.printf("%-15s %-16s %10.2f руб.%n", p.getName(), p.getCategory().getTitle(), p.getCost());
        }
        System.out.println();

        // values() возвращает все значения перечисления в порядке объявления
        System.out.println("Сумма по категориям:");
        for (Category c : Category.values()) {
            System.out.printf("%-16s %10.2f руб.%n", c.getTitle(), getCategoryTotal(cart, c));
        }
        System.out.println();

        // категорию можно получить по имени, например из настроек или файла
        Category food = Category.valueOf("FOOD");
        System.out.println("valueOf(\"FOOD\") = " + food + ", ordinal = " + food.ordinal());

        try {
            Category.valueOf("TOYS");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: категории TOYS нет в магазине");
        }
    }
}

// категории товаров в магазине
enum Category {
    ELECTRONICS("Электроника"),
    FOOD("Продукты"),
    ACCESSORIES("Аксессуары"),
    HOME("Товары для дома");

    // название, которое видит покупатель на сайте
    private final String title;

    // конструктор enum всегда private, объекты создаются только в списке выше
    Category(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    // поиск категории по названию, которое ввел покупатель
    public static Category fromTitle(String title) {
        for (Category c : values()) {
            if (c.title.equalsIgnoreCase(title)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Нет категории " + title);
    }
}

abstract class Product implements Comparable<Product> {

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

class PieceProduct extends Product {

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

class DiscountProduct extends PieceProduct {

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

class WeightProduct extends Product {

    private double weight;

    // price здесь - цена за кг
    public WeightProduct(String name, Category category, double price, double weight) {
        super(name, category, price);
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
    public String getDetails() {
        return "weight=" + weight + " кг";
    }
}
