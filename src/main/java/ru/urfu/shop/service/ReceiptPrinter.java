package ru.urfu.shop.service;

import ru.urfu.shop.model.Category;
import ru.urfu.shop.model.Order;
import ru.urfu.shop.model.Product;

// печать чека: товары по категориям, промокод, доставка и итог
public class ReceiptPrinter {

    public static void print(Order order) {
        System.out.println("Заказ N " + order.getNumber());
        for (Category c : Category.values()) {
            boolean header = false;
            for (Product p : order.getItems()) {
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

        System.out.println();
        System.out.printf("Товары: %.2f руб.%n", order.getTotal());
        if (order.getPromo() != null) {
            System.out.printf("Промокод %s: -%.2f руб.%n", order.getPromo().code(), order.getDiscount());
        }
        System.out.printf("Доставка: %.2f руб.%n", order.getDelivery());
        System.out.printf("К оплате: %.2f руб.%n", order.getToPay());
    }
}
