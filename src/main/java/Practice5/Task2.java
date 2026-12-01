package Practice5;

import java.util.ArrayList;
import java.util.List;

public class Task2 {

    // сумма по корзине, метод не знает, какие именно товары в списке
    static double getTotal(List<Product> items) {
        double total = 0;
        for (Product p : items) {
            total += p.getCost();
        }
        return total;
    }

    // самая дорогая позиция, ищется обычным перебором
    static Product getMostExpensive(List<Product> items) {
        Product max = items.get(0);
        for (Product p : items) {
            if (p.getCost() > max.getCost()) {
                max = p;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // в списке общего типа Product лежат товары разных классов
        List<Product> cart = new ArrayList<>();
        cart.add(new PieceProduct("Клавиатура", 2490, 1));
        cart.add(new DiscountProduct("Наушники", 3500, 2, 15));
        cart.add(new PieceProduct("Кабель USB-C", 390, 3));
        cart.add(new WeightProduct("Кофе в зернах", 1800, 0.75));
        cart.add(new WeightProduct("Сыр", 950, 0.4));

        System.out.println("Корзина:");
        for (Product p : cart) {
            System.out.printf("%-15s %10.2f руб.  %s%n", p.getName(), p.getCost(), p.getDetails());
        }
        System.out.printf("Итого: %.2f руб.%n", getTotal(cart));
        System.out.println();

        Product max = getMostExpensive(cart);
        System.out.println("Самая дорогая позиция: " + max);
        System.out.println();

        // то же самое работает и с массивом общего типа
        Product[] gifts = {
                new PieceProduct("Открытка", 150, 2),
                new WeightProduct("Конфеты", 1200, 0.3)
        };
        double giftsTotal = 0;
        for (Product p : gifts) {
            giftsTotal += p.getCost();
        }
        System.out.printf("Подарки в массиве: %d шт., на сумму %.2f руб.%n", gifts.length, giftsTotal);
    }
}
