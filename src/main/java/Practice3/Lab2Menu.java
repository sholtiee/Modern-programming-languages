package Practice3;

import java.util.Scanner;

public class Lab2Menu {

    // скидка дается, если сумма заказа не меньше порога
    static final double DISCOUNT_LIMIT = 5000;
    static final double DISCOUNT_PERCENT = 10;

    // Вывод главного меню
    static void printMenu() {
        System.out.println();
        System.out.println("Главное меню");
        System.out.println("1 - рассчитать стоимость заказа");
        System.out.println("2 - информация о программе");
        System.out.println("3 - информация о разработчике");
        System.out.println("0 - выход");
        System.out.print("Выберите пункт: ");
    }

    // Чтение пункта меню
    static Integer readMenuChoice(Scanner scanner) {
        while (true) {
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 0 && choice <= 3) {
                    return choice;
                }
            } catch (NumberFormatException ex) {
                // неверный ввод, просим еще раз
            }
            System.out.print("Неверный пункт меню, повторите ввод: ");
        }
    }

    // Проверка параметров: params[0] - цена товара, params[1] - количество
    static boolean check(double[] params) {
        if (params[0] <= 0 || Double.isNaN(params[0]) || Double.isInfinite(params[0])) {
            return false;
        }
        return params[1] >= 1 && params[1] == Math.floor(params[1]) && !Double.isInfinite(params[1]);
    }

    // Ввод одного числа, возвращает null при вводе "выход"
    static Double readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine().trim().replace(',', '.');
            if (line.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.print("Введено не число, повторите ввод: ");
            }
        }
    }

    // Ввод параметров, возвращает массив {цена, количество} или null при вводе "выход"
    static double[] readParams(Scanner scanner) {
        while (true) {
            Double price = readNumber(scanner, "Введите цену товара (руб.) или \"выход\" для возврата в меню: ");
            if (price == null) {
                return null;
            }
            Double count = readNumber(scanner, "Введите количество (шт.): ");
            if (count == null) {
                return null;
            }
            double[] params = {price, count};
            if (check(params)) {
                return params;
            }
            System.out.println("Цена должна быть больше нуля, количество - целым числом от 1.");
        }
    }

    // Расчет заказа: результат {сумма без скидки, скидка, итого}
    static double[] calculate(double[] params) {
        double sum = params[0] * params[1];
        double discount = 0;
        if (sum >= DISCOUNT_LIMIT) {
            discount = sum * DISCOUNT_PERCENT / 100;
        }
        return new double[]{sum, discount, sum - discount};
    }

    static void printResult(double[] result) {
        System.out.printf("Сумма без скидки: %.2f руб.%n", result[0]);
        System.out.printf("Скидка: %.2f руб.%n", result[1]);
        System.out.printf("К оплате: %.2f руб.%n", result[2]);
    }

    static void printAbout() {
        System.out.println("Программа считает стоимость заказа в интернет-магазине.");
        System.out.println("Стоимость = цена * количество. При сумме от " + DISCOUNT_LIMIT
                + " руб. дается скидка " + DISCOUNT_PERCENT + "%.");
    }

    static void printDeveloper() {
        System.out.println("Разработчик: Вальтер Михаил Сергеевич, УрФУ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            Integer choice = readMenuChoice(scanner);
            if (choice == null) {
                break;
            }
            switch (choice) {
                case 1:
                    double[] params = readParams(scanner);
                    if (params != null) {
                        printResult(calculate(params));
                    }
                    break;
                case 2:
                    printAbout();
                    break;
                case 3:
                    printDeveloper();
                    break;
                default:
                    running = false;
            }
        }
        System.out.println("Работа завершена.");
    }
}
