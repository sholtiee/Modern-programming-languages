package Practice6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Итоговая программа ЛР6: оформление заказа в интернет-магазине.
 *
 * Перечисление Category задает фиксированный набор категорий товаров. Каждый товар
 * хранит свою категорию, у категории есть поле title с названием для покупателя.
 * Чек заказа печатается по категориям (перебор Category.values()), а срок возврата
 * для каждой категории выбирается switch-выражением в ReturnPolicy.
 *
 * Запись PromoCode описывает промокод покупателя. После выдачи промокод не меняется,
 * поэтому сделан record: поля final, equals(), hashCode() и toString() создает компилятор.
 * PromoCode реализует Comparable, поэтому промокоды в личном кабинете сортируются
 * встроенной сортировкой. При оформлении заказ сам выбирает промокод, который дает
 * наибольшую скидку именно для этой корзины.
 */
public class Task6 {

    public static void main(String[] args) {
        Order order = new Order(1024);
        order.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        order.add(new DiscountProduct("Наушники", Category.ELECTRONICS, 3500, 2, 15));
        order.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 3));
        order.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 0.75));
        order.add(new DiscountProduct("Термокружка", Category.HOME, 1100, 1, 30));
        order.add(new WeightProduct("Сыр", Category.FOOD, 950, 0.4));

        List<PromoCode> codes = new ArrayList<>();
        codes.add(new PromoCode("TECH10", Category.ELECTRONICS, 10));
        codes.add(new PromoCode("COFFEE15", Category.FOOD, 15));
        codes.add(new PromoCode("CABLE15", Category.ACCESSORIES, 15));
        codes.add(new PromoCode("WINTER25", Category.HOME, 25));

        Collections.sort(codes, Collections.reverseOrder());
        System.out.println("Промокоды покупателя:");
        for (PromoCode p : codes) {
            System.out.printf("%-10s %3d%% на категорию \"%s\", для этого заказа %.2f руб.%n",
                    p.code(), p.percent(), p.category().getTitle(), order.getPromoDiscount(p));
        }
        System.out.println();

        order.applyBestPromo(codes);
        order.printReceipt();
    }
}

class Order {

    // при заказе от этой суммы доставка бесплатная
    static final double FREE_DELIVERY = 5000;
    static final double DELIVERY_PRICE = 300;

    private int number;
    private List<Product> items = new ArrayList<>();
    private PromoCode promo;

    public Order(int number) {
        this.number = number;
    }

    public void add(Product p) {
        items.add(p);
    }

    public double getTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getCost();
        }
        return total;
    }

    // сколько даст промокод, если применить его к этому заказу
    public double getPromoDiscount(PromoCode code) {
        double sum = 0;
        for (Product p : items) {
            sum += code.getDiscount(p);
        }
        return sum;
    }

    // самый большой процент не всегда дает самую большую скидку,
    // поэтому скидка считается для каждого промокода.
    // список заранее отсортирован по убыванию процента, и при равной скидке
    // остается промокод с большим процентом
    public void applyBestPromo(List<PromoCode> codes) {
        List<PromoCode> sorted = new ArrayList<>(codes);
        sorted.sort(Collections.reverseOrder());
        promo = null;
        double best = 0;
        for (PromoCode c : sorted) {
            double d = getPromoDiscount(c);
            if (d > best) {
                best = d;
                promo = c;
            }
        }
    }

    public void printReceipt() {
        System.out.println("Заказ N " + number);
        for (Category c : Category.values()) {
            boolean header = false;
            for (Product p : items) {
                if (p.getCategory() != c) {
                    continue;
                }
                if (!header) {
                    int days = ReturnPolicy.getReturnDays(c);
                    String ret = days == 0 ? "без возврата" : "возврат " + days + " дн.";
                    System.out.println(c.getTitle() + " (" + ret + "):");
                    header = true;
                }
                System.out.printf("   %-15s %10.2f руб.  (%s)%n", p.getName(), p.getCost(), p.getDetails());
            }
        }

        double total = getTotal();
        double discount = promo == null ? 0 : getPromoDiscount(promo);
        double sum = total - discount;
        double delivery = sum >= FREE_DELIVERY ? 0 : DELIVERY_PRICE;
        System.out.println();
        System.out.printf("Товары: %.2f руб.%n", total);
        if (promo != null) {
            System.out.printf("Промокод %s: -%.2f руб.%n", promo.code(), discount);
        }
        System.out.printf("Доставка: %.2f руб.%n", delivery);
        System.out.printf("К оплате: %.2f руб.%n", sum + delivery);
    }
}
