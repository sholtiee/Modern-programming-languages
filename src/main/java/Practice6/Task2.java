package Practice6;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/*
 * Покупатель получил заказ и через несколько дней хочет вернуть часть товаров.
 * Срок возврата в магазине зависит от категории товара, он выбирается
 * switch-выражением по значению Category.
 */
public class Task2 {

    public static void main(String[] args) {
        List<Product> order = new ArrayList<>();
        order.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        order.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 3));
        order.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 0.75));
        order.add(new PieceProduct("Настольная лампа", Category.HOME, 1590, 1));

        LocalDate received = LocalDate.of(2026, 11, 18);
        LocalDate today = LocalDate.of(2026, 12, 5);
        long days = ChronoUnit.DAYS.between(received, today);
        System.out.println("Заказ получен " + received + ", прошло дней: " + days);
        System.out.println();

        for (Product p : order) {
            int limit = ReturnPolicy.getReturnDays(p.getCategory());
            String result;
            if (limit == 0) {
                result = "возврату не подлежит";
            } else if (ReturnPolicy.canReturn(p.getCategory(), days)) {
                result = "можно вернуть (срок " + limit + " дн.)";
            } else {
                result = "срок возврата истек (" + limit + " дн.)";
            }
            System.out.printf("%-17s %-12s %s%n", p.getName(), p.getCategory(), result);
        }
    }
}

// условия возврата товара надлежащего качества в магазине
class ReturnPolicy {

    // сколько дней после получения можно вернуть товар.
    // default не нужен: если в Category добавят новую категорию и забудут ее здесь,
    // switch-выражение не скомпилируется
    static int getReturnDays(Category category) {
        return switch (category) {
            case FOOD -> 0;
            case ELECTRONICS -> 14;
            case ACCESSORIES, HOME -> 30;
        };
    }

    static boolean canReturn(Category category, long daysAfterReceive) {
        int limit = getReturnDays(category);
        return limit > 0 && daysAfterReceive <= limit;
    }
}
