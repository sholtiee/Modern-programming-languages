package ru.urfu.shop.app;

import ru.urfu.shop.model.Category;
import ru.urfu.shop.model.DiscountProduct;
import ru.urfu.shop.model.Order;
import ru.urfu.shop.model.PieceProduct;
import ru.urfu.shop.model.PromoCode;
import ru.urfu.shop.model.WeightProduct;
import ru.urfu.shop.service.ReceiptPrinter;

import java.util.ArrayList;
import java.util.List;

/*
 * ЛР7: проект "интернет-магазин" из ЛР4-ЛР6 разложен по пакетам ru.urfu.shop:
 * model - товары, категории, промокоды, заказ;
 * service - правила возврата, печать чека;
 * app - запуск программы.
 */
public class ShopApp {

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
        order.applyBestPromo(codes);
        ReceiptPrinter.print(order);
    }
}
