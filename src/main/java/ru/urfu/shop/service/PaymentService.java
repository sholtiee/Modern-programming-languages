package ru.urfu.shop.service;

import ru.urfu.shop.exception.PaymentException;
import ru.urfu.shop.model.BankCard;
import ru.urfu.shop.model.Order;

public class PaymentService {

    // списывает с карты сумму заказа.
    // если заказ нельзя оплатить, Order выбросит OrderStateException,
    // если на карте не хватает денег - выбрасывается PaymentException
    public static void pay(Order order, BankCard card) throws PaymentException {
        order.checkCanPay();
        double sum = order.getToPay();
        if (card.getBalance() < sum) {
            String msg = String.format("оплата заказа N %d картой %s отклонена, нужно %.2f руб., на карте %.2f руб.",
                    order.getNumber(), card.getShortNumber(), sum, card.getBalance());
            throw new PaymentException(msg, sum - card.getBalance());
        }
        card.withdraw(sum);
        order.markPaid();
    }
}
