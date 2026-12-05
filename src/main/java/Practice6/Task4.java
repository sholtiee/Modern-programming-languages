package Practice6;

import java.util.ArrayList;
import java.util.List;

/*
 * Промокод выдается покупателю один раз и потом не меняется: код, категория
 * и процент скидки остаются такими же до конца акции. Если магазин решил поменять
 * скидку, покупателю выдается новый промокод. Поэтому промокод сделан записью (record).
 * Для записи компилятор сам создает private final поля, конструктор,
 * методы code(), category(), percent(), а также equals(), hashCode() и toString().
 */
public class Task4 {

    // сумма скидки по промокоду для всей корзины
    static double getPromoDiscount(List<Product> items, PromoCode promo) {
        double sum = 0;
        for (Product p : items) {
            sum += promo.getDiscount(p);
        }
        return sum;
    }

    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        cart.add(new DiscountProduct("Наушники", Category.ELECTRONICS, 3500, 2, 15));
        cart.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 3));
        cart.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 0.75));

        PromoCode promo = new PromoCode("TECH10", Category.ELECTRONICS, 10);
        System.out.println(promo);
        System.out.println("Код: " + promo.code() + ", категория: " + promo.category().getTitle()
                + ", скидка: " + promo.percent() + "%");
        System.out.println();

        for (Product p : cart) {
            System.out.printf("%-15s %10.2f руб.  скидка %8.2f руб.%n",
                    p.getName(), p.getCost(), promo.getDiscount(p));
        }
        System.out.printf("Скидка по промокоду: %.2f руб.%n", getPromoDiscount(cart, promo));
        System.out.println();

        // promo.percent = 20; - не скомпилируется, поля записи final
        // вместо изменения создается новый промокод, старый остается прежним
        PromoCode bigger = promo.withPercent(20);
        System.out.println("Старый: " + promo);
        System.out.println("Новый:  " + bigger);
        System.out.printf("Скидка по новому промокоду: %.2f руб.%n", getPromoDiscount(cart, bigger));
        System.out.println();

        // equals() сравнивает значения полей, а не ссылки
        PromoCode same = new PromoCode("TECH10", Category.ELECTRONICS, 10);
        System.out.println("promo == same: " + (promo == same));
        System.out.println("promo.equals(same): " + promo.equals(same));
        System.out.println();

        try {
            new PromoCode("FREE", Category.FOOD, 90);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

// промокод на скидку для товаров одной категории.
// наследоваться от класса запись не может (она уже наследует java.lang.Record),
// но интерфейсы реализовывать может
record PromoCode(String code, Category category, int percent) implements Comparable<PromoCode> {

    // компактный конструктор: только проверки, поля присвоит компилятор
    PromoCode {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Не указан код");
        }
        if (category == null) {
            throw new IllegalArgumentException("Не указана категория");
        }
        if (percent < 1 || percent > 50) {
            throw new IllegalArgumentException("Скидка по промокоду должна быть от 1 до 50%");
        }
    }

    // скидка по промокоду для одной позиции, на другие категории не действует
    double getDiscount(Product p) {
        if (p.getCategory() != category) {
            return 0;
        }
        return p.getCost() * percent / 100;
    }

    PromoCode withPercent(int newPercent) {
        return new PromoCode(code, category, newPercent);
    }

    // промокоды сравниваются по проценту скидки, при равном проценте - по коду
    @Override
    public int compareTo(PromoCode other) {
        int res = Integer.compare(percent, other.percent);
        if (res == 0) {
            res = code.compareTo(other.code);
        }
        return res;
    }
}
