package Practice3;

import java.util.Scanner;

public class Lab2Menu {

    static final double C = 299_792_458;

    // Вывод главного меню
    static void printMenu() {
        System.out.println();
        System.out.println("Главное меню");
        System.out.println("1 - выполнить расчет");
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

    // Проверка параметров: params[0] - масса, params[1] - скорость света
    static boolean check(double[] params) {
        return params[0] >= 0 && !Double.isNaN(params[0]) && !Double.isInfinite(params[0]);
    }

    // Ввод параметров, возвращает массив {m, c} или null при вводе "выход"
    static double[] readParams(Scanner scanner) {
        System.out.print("Введите m (кг) или \"выход\" для возврата в меню: ");
        while (true) {
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine().trim().replace(',', '.');
            if (line.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                double[] params = {Double.parseDouble(line), C};
                if (check(params)) {
                    return params;
                }
                System.out.print("Масса должна быть неотрицательным числом, повторите ввод: ");
            } catch (NumberFormatException ex) {
                System.out.print("Введено не число, повторите ввод: ");
            }
        }
    }

    // Расчет энергии по формуле E = m * c^2, результат в массиве из одного элемента
    static double[] calculate(double[] params) {
        double energy = params[0] * params[1] * params[1];
        return new double[]{energy};
    }

    static void printResult(double[] result) {
        System.out.printf("E = %.2f Дж%n", result[0]);
    }

    static void printAbout() {
        System.out.println("Программа вычисляет энергию покоя по формуле E = m * c^2.");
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
