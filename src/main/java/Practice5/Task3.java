package Practice5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task3 {

    static void printCart(List<Product> items) {
        for (Product p : items) {
            System.out.printf("%-15s %10.2f руб.%n", p.getName(), p.getCost());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new PieceProduct("Клавиатура", 2490, 1));
        cart.add(new DiscountProduct("Наушники", 3500, 2, 15));
        cart.add(new PieceProduct("Кабель USB-C", 390, 3));
        cart.add(new WeightProduct("Кофе в зернах", 1800, 0.75));
        cart.add(new WeightProduct("Сыр", 950, 0.4));
        cart.add(new PieceProduct("Коврик для мыши", 690, 2));

        System.out.println("Порядок добавления в корзину:");
        printCart(cart);

        // Product реализует Comparable, поэтому компаратор передавать не нужно
        Collections.sort(cart);
        System.out.println("По возрастанию стоимости:");
        printCart(cart);

        cart.sort(Collections.reverseOrder());
        System.out.println("По убыванию стоимости:");
        printCart(cart);

        System.out.println("Самая дешевая позиция: " + Collections.min(cart));
        System.out.println("Самая дорогая позиция: " + Collections.max(cart));

        Product a = new PieceProduct("Кабель USB-C", 390, 3);
        Product b = new WeightProduct("Кофе в зернах", 1800, 0.75);
        System.out.println("a.compareTo(b) = " + a.compareTo(b));
        System.out.println("b.compareTo(a) = " + b.compareTo(a));
    }
}
