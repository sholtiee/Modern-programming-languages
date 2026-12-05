package Practice6;

import java.util.ArrayList;
import java.util.List;

/*
 * В Category добавлено поле title - название категории на русском.
 * Покупатель на сайте выбирает категорию по названию, а в программе
 * дальше работа идет уже со значением enum.
 */
public class Task3 {

    // товары каталога из выбранной категории
    static List<Product> filter(List<Product> catalog, Category category) {
        List<Product> res = new ArrayList<>();
        for (Product p : catalog) {
            if (p.getCategory() == category) {
                res.add(p);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println("Категории магазина:");
        for (Category c : Category.values()) {
            System.out.printf("%-12s %-16s возврат %d дн.%n",
                    c.name(), c.getTitle(), ReturnPolicy.getReturnDays(c));
        }
        System.out.println();

        List<Product> catalog = new ArrayList<>();
        catalog.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        catalog.add(new PieceProduct("Мышь", Category.ELECTRONICS, 1290, 1));
        catalog.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 1));
        catalog.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 1));
        catalog.add(new PieceProduct("Настольная лампа", Category.HOME, 1590, 1));
        catalog.add(new PieceProduct("Чехол для ноутбука", Category.ACCESSORIES, 1150, 1));

        // так приходит выбор покупателя из фильтра на сайте
        String[] requests = {"Аксессуары", "электроника", "Игрушки"};
        for (String r : requests) {
            try {
                Category c = Category.fromTitle(r);
                System.out.println("Фильтр \"" + r + "\" -> " + c);
                for (Product p : filter(catalog, c)) {
                    System.out.printf("   %-20s %8.2f руб.%n", p.getName(), p.getPrice());
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Фильтр \"" + r + "\": " + e.getMessage());
            }
        }
    }
}
