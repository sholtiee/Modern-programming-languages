package ru.urfu.shop.model;

import ru.urfu.shop.exception.OrderStateException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    // при заказе от этой суммы доставка бесплатная
    public static final double FREE_DELIVERY = 5000;
    public static final double DELIVERY_PRICE = 300;

    private int number;
    private List<Product> items = new ArrayList<>();
    private PromoCode promo;
    private boolean paid;

    public Order(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public boolean isPaid() {
        return paid;
    }

    public PromoCode getPromo() {
        return promo;
    }

    // снаружи список можно только читать, товары добавляются через add()
    public List<Product> getItems() {
        return Collections.unmodifiableList(items);
    }

    // оплаченный заказ уже собирается на складе, менять его состав нельзя
    public void add(Product p) {
        if (paid) {
            throw new OrderStateException(number, "уже оплачен, добавить товар \""
                    + p.getName() + "\" нельзя");
        }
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

    public double getDiscount() {
        return promo == null ? 0 : getPromoDiscount(promo);
    }

    public double getDelivery() {
        return getTotal() - getDiscount() >= FREE_DELIVERY ? 0 : DELIVERY_PRICE;
    }

    public double getToPay() {
        return getTotal() - getDiscount() + getDelivery();
    }

    // выбирается промокод, который дает наибольшую скидку для этой корзины.
    // при равной скидке остается промокод с большим процентом
    public void applyBestPromo(List<PromoCode> codes) {
        if (paid) {
            throw new OrderStateException(number, "уже оплачен, применить промокод нельзя");
        }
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

    // заказ можно оплатить один раз и только если в нем есть товары
    public void checkCanPay() {
        if (paid) {
            throw new OrderStateException(number, "уже оплачен, повторная оплата невозможна");
        }
        if (items.isEmpty()) {
            throw new OrderStateException(number, "в заказе нет товаров, оплачивать нечего");
        }
    }

    public void markPaid() {
        checkCanPay();
        paid = true;
    }
}
