package Practice5;

/*
 * Продолжение проекта "интернет-магазин" из ЛР3 и ЛР4.
 * Product теперь абстрактный класс: просто "товар" создать нельзя,
 * создается только конкретный вид товара.
 * PieceProduct - штучный товар, стоимость = цена * количество.
 * DiscountProduct - штучный товар по акции, стоимость уменьшается на процент скидки.
 * WeightProduct - весовой товар, цена за кг, стоимость = цена * вес.
 */
public class Task1 {

    // метод принимает любой товар, какой именно - узнается только при запуске
    static void printInfo(Product p) {
        System.out.println(p);
        System.out.printf("Стоимость = %.2f руб.%n", p.getCost());
        System.out.println();
    }

    public static void main(String[] args) {
        // Product p = new Product("Товар", 100); - не скомпилируется, класс абстрактный

        Product p1 = new PieceProduct("Клавиатура", 2490, 1);
        Product p2 = new DiscountProduct("Наушники", 3500, 2, 15);
        Product p3 = new WeightProduct("Кофе в зернах", 1800, 0.75);

        printInfo(p1);
        printInfo(p2);
        printInfo(p3);

        try {
            Product bad = new WeightProduct("Сыр", 950, 0);
            printInfo(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

abstract class Product implements Comparable<Product> {

    private String name;
    private double price;

    public Product(String name, double price) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Не указано название товара");
        }
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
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
        return getClass().getSimpleName() + "{name=" + name + ", price=" + price + ", " + getDetails() + "}";
    }
}

class PieceProduct extends Product {

    private int count;

    public PieceProduct(String name, double price, int count) {
        super(name, price);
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
    public String getDetails() {
        return super.getDetails() + ", discount=" + discount + "%";
    }
}

class WeightProduct extends Product {

    private double weight;

    // price здесь - цена за кг
    public WeightProduct(String name, double price, double weight) {
        super(name, price);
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
