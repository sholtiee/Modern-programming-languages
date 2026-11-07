package Practice4;

import java.util.Objects;

public class Task2 {

    public static void main(String[] args) {
        System.out.println("Накопительный счет: доход за год = баланс * ставка / 100.");
        System.out.println("Кредитный счет: можно уйти в минус до кредитного лимита, доступно = баланс + лимит.");
        System.out.println();

        Account a1 = new BankAccount("40817-001", "Иванов И.И.", 5000);
        Account a2 = new SavingsAccount("40817-002", "Петров П.П.", 20000, 8);
        Account a3 = new CreditAccount("40817-003", "Сидорова А.В.", 1000, 15000);

        a1.deposit(1500);
        a1.withdraw(2000);
        a2.deposit(5000);
        a3.withdraw(4000);

        // вызывается getDescription() того класса, которым объект создан
        System.out.println(a1.getDescription());
        System.out.println(a2.getDescription());
        System.out.println(a3.getDescription());
        System.out.println();

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.out.println();

        Account b1 = new SavingsAccount("40817-002", "Петров П.П.", 25000, 8);
        Account b2 = new SavingsAccount("40817-002", "Петров П.П.", 25000, 10);
        System.out.println("a2.equals(b1): " + a2.equals(b1));
        System.out.println("a2.equals(b2): " + a2.equals(b2));
        System.out.println("hashCode a2 = " + a2.hashCode() + ", b1 = " + b1.hashCode());

        try {
            a1.withdraw(100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

class Account {

    private String number;
    private String owner;
    private double balance;

    public Account(String number, String owner, double balance) {
        if (number == null || number.isEmpty()) {
            throw new IllegalArgumentException("Пустой номер счета");
        }
        if (owner == null || owner.isEmpty()) {
            throw new IllegalArgumentException("Не указан владелец");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double sum) {
        if (sum <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        balance += sum;
    }

    public void withdraw(double sum) {
        if (sum <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        if (sum > getAvailable()) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        balance -= sum;
    }

    // сколько можно снять, у обычного счета это весь баланс
    public double getAvailable() {
        return balance;
    }

    public String getDescription() {
        return "Счет " + number + ", владелец " + owner + ", баланс " + balance;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": number=" + number + ", owner=" + owner + ", balance=" + balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(account.balance, balance) == 0
                && number.equals(account.number)
                && owner.equals(account.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, owner, balance);
    }
}

class BankAccount extends Account {

    public BankAccount(String number, String owner, double balance) {
        super(number, owner, balance);
    }

    @Override
    public String getDescription() {
        return "Расчетный счет " + getNumber() + ", владелец " + getOwner() + ", баланс " + getBalance();
    }
}

class SavingsAccount extends Account {

    private double rate;

    public SavingsAccount(String number, String owner, double balance, double rate) {
        super(number, owner, balance);
        if (rate < 0) {
            throw new IllegalArgumentException("Ставка не может быть отрицательной");
        }
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }

    public double getYearIncome() {
        return getBalance() * rate / 100;
    }

    @Override
    public String getDescription() {
        return "Накопительный счет " + getNumber() + ", владелец " + getOwner() + ", баланс " + getBalance()
                + ", ставка " + rate + "%, доход за год " + getYearIncome();
    }

    @Override
    public String toString() {
        return super.toString() + ", rate=" + rate;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SavingsAccount that = (SavingsAccount) o;
        return Double.compare(that.rate, rate) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), rate);
    }
}

class CreditAccount extends Account {

    private double limit;

    public CreditAccount(String number, String owner, double balance, double limit) {
        super(number, owner, balance);
        if (limit < 0) {
            throw new IllegalArgumentException("Лимит не может быть отрицательным");
        }
        this.limit = limit;
    }

    public double getLimit() {
        return limit;
    }

    @Override
    public double getAvailable() {
        return getBalance() + limit;
    }

    @Override
    public String getDescription() {
        return "Кредитный счет " + getNumber() + ", владелец " + getOwner() + ", баланс " + getBalance()
                + ", лимит " + limit + ", доступно " + getAvailable();
    }

    @Override
    public String toString() {
        return super.toString() + ", limit=" + limit;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CreditAccount that = (CreditAccount) o;
        return Double.compare(that.limit, limit) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), limit);
    }
}
