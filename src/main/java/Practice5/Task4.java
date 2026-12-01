package Practice5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Итоговая программа ЛР5: оформление заказа в интернет-магазине.
 *
 * Абстрактный класс Product задает то, что есть у любого товара: название, цену,
 * проверку этих данных в конструкторе и вывод toString(). Методы getCost() и getDetails()
 * объявлены абстрактными, потому что стоимость считается по-разному: у штучного товара
 * по количеству, у товара по акции еще со скидкой, у весового по весу. Каждый наследник
 * обязан их написать, иначе он не скомпилируется. Объект "просто товар" создать нельзя,
 * так как непонятно, как считать его стоимость.
 * Благодаря этому заказ хранит список List<Product> и считает сумму, не зная,
 * какие классы товаров в нем лежат. Новый вид товара добавляется еще одним наследником,
 * код заказа при этом не меняется.
 *
 * Интерфейс Comparable<Product> задает естественный порядок товаров: по стоимости
 * позиции, а при равной стоимости по названию. Поэтому Collections.sort(), Collections.max()
 * и Collections.reverseOrder() работают с корзиной без отдельного компаратора.
 */
public class Task4 {

    // при заказе от этой суммы доставка бесплатная
    static final double FREE_DELIVERY = 5000;
    static final double DELIVERY_PRICE = 300;

    static double getTotal(List<Product> items) {
        double total = 0;
        for (Product p : items) {
            total += p.getCost();
        }
        return total;
    }

    public static void main(String[] args) {
        List<Product> order = new ArrayList<>();
        order.add(new WeightProduct("Кофе в зернах", 1800, 0.75));
        order.add(new PieceProduct("Клавиатура", 2490, 1));
        order.add(new DiscountProduct("Наушники", 3500, 2, 15));
        order.add(new PieceProduct("Кабель USB-C", 390, 3));
        order.add(new DiscountProduct("Термокружка", 1100, 1, 30));
        order.add(new WeightProduct("Сыр", 950, 0.4));

        // самые дорогие позиции показываются первыми
        Collections.sort(order, Collections.reverseOrder());

        System.out.println("Заказ:");
        int i = 1;
        for (Product p : order) {
            System.out.printf("%d. %-15s %10.2f руб.  (%s)%n", i, p.getName(), p.getCost(), p.getDetails());
            i++;
        }

        double total = getTotal(order);
        double delivery = total >= FREE_DELIVERY ? 0 : DELIVERY_PRICE;
        System.out.println();
        System.out.printf("Товары: %.2f руб.%n", total);
        System.out.printf("Доставка: %.2f руб.%n", delivery);
        System.out.printf("К оплате: %.2f руб.%n", total + delivery);
        System.out.println();
        System.out.println("Самая дорогая позиция: " + Collections.max(order).getName());
        System.out.println("Самая дешевая позиция: " + Collections.min(order).getName());
    }
}
