package ru.urfu.shop.model;

// банковская карта покупателя, с которой списывается оплата заказа
public class BankCard {

    private String number;
    private double balance;

    public BankCard(String number, double balance) {
        if (number == null || !number.matches("\\d{16}")) {
            throw new IllegalArgumentException("Номер карты должен состоять из 16 цифр");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс карты не может быть отрицательным");
        }
        this.number = number;
        this.balance = balance;
    }

    // в сообщениях показываются только последние 4 цифры
    public String getShortNumber() {
        return "*" + number.substring(12);
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double sum) {
        if (sum <= 0 || sum > balance) {
            throw new IllegalArgumentException("Нельзя списать " + sum + " руб.");
        }
        balance -= sum;
    }
}
