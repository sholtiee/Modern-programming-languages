package ru.urfu.shop.exception;

/*
 * Проверяемое исключение: банк отклонил оплату заказа.
 * Программа не может заранее гарантировать, что на карте хватит денег,
 * поэтому компилятор требует, чтобы вызывающий код обработал эту ситуацию
 * (например, предложил покупателю другую карту).
 */
public class PaymentException extends Exception {

    // сколько не хватило на карте
    private double lack;

    public PaymentException(String message, double lack) {
        super(message);
        this.lack = lack;
    }

    public double getLack() {
        return lack;
    }
}
