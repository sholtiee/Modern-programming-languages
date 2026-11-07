package Practice4;

public class Task4 {

    public static void main(String[] args) {
        // используются классы счетов из Task2
        System.out.println("Общий результат: суммарные деньги банка на всех счетах (сумма балансов).");
        System.out.println("Долг по кредитному счету входит в сумму со знаком минус.");
        System.out.println();

        Account[] accounts = new Account[6];
        accounts[0] = new BankAccount("40817-101", "Иванов И.И.", 3000);
        accounts[1] = new BankAccount("40817-102", "Кузнецова Е.А.", 12500);
        accounts[2] = new SavingsAccount("40817-103", "Петров П.П.", 50000, 7);
        accounts[3] = new SavingsAccount("40817-104", "Смирнов Д.О.", 18000, 9.5);
        accounts[4] = new CreditAccount("40817-105", "Сидорова А.В.", 2000, 10000);
        accounts[5] = new CreditAccount("40817-106", "Морозов К.Н.", 0, 30000);

        // по кредитным счетам сняли больше, чем было
        accounts[4].withdraw(5000);
        accounts[5].withdraw(12000);

        double total = 0;
        for (int i = 0; i < accounts.length; i++) {
            System.out.println(accounts[i].getDescription());
            System.out.println(accounts[i].toString());
            System.out.println();
            total += accounts[i].getBalance();
        }
        System.out.printf("Сумма балансов всех счетов = %.2f%n", total);
    }
}
