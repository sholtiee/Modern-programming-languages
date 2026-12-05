package ru.urfu.shop.exception;

/*
 * Непроверяемое исключение: действие с заказом, которое не допускает его состояние.
 * Например, добавить товар в уже оплаченный заказ или оплатить пустой заказ.
 * Это нарушение правил магазина, которое можно не допустить проверкой заранее
 * (isPaid(), getItems().isEmpty()), поэтому объявлять его в throws не нужно.
 */
public class OrderStateException extends RuntimeException {

    private int orderNumber;

    public OrderStateException(int orderNumber, String message) {
        super("Заказ N " + orderNumber + ": " + message);
        this.orderNumber = orderNumber;
    }

    public int getOrderNumber() {
        return orderNumber;
    }
}
