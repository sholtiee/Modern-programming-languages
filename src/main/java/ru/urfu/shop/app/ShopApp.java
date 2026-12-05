package ru.urfu.shop.app;

import ru.urfu.shop.exception.OrderStateException;
import ru.urfu.shop.exception.PaymentException;
import ru.urfu.shop.model.BankCard;
import ru.urfu.shop.model.Category;
import ru.urfu.shop.model.DiscountProduct;
import ru.urfu.shop.model.Order;
import ru.urfu.shop.model.PieceProduct;
import ru.urfu.shop.model.Product;
import ru.urfu.shop.model.PromoCode;
import ru.urfu.shop.model.WeightProduct;
import ru.urfu.shop.service.Catalog;
import ru.urfu.shop.service.CatalogStorage;
import ru.urfu.shop.service.PaymentService;
import ru.urfu.shop.service.ReceiptPrinter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/*
 * ЛР7: проект "интернет-магазин" из ЛР4-ЛР6 разложен по пакетам ru.urfu.shop:
 * model - товары, категории, промокоды, заказ, банковская карта;
 * service - каталог, правила возврата, печать чека, оплата;
 * exception - собственные исключения магазина;
 * app - запуск программы.
 *
 * Стандартные исключения:
 * NoSuchElementException - покупатель ввел товар, которого нет в каталоге;
 * NumberFormatException - количество или вес введены не числом (например "0,75" с запятой);
 * IllegalArgumentException - число введено, но недопустимое (0 штук).
 *
 * Собственные исключения:
 * PaymentException (проверяемое) - на карте не хватает денег, банк отклонил оплату;
 * OrderStateException (непроверяемое) - действие, которое не допускает состояние заказа:
 * изменение или повторная оплата оплаченного заказа, оплата пустого заказа.
 *
 * ЛР8: проект собирается Maven, каталог хранится в файле data/catalog.csv
 * (библиотека Apache Commons CSV). При запуске каталог читается из файла,
 * после добавления или удаления товара файл перезаписывается.
 * Если файла еще нет, создается каталог по умолчанию и сразу сохраняется.
 */
public class ShopApp {

    static final Path CATALOG_FILE = Path.of("data", "catalog.csv");

    // каталог по умолчанию, нужен только при первом запуске
    static Catalog createCatalog() {
        Catalog catalog = new Catalog();
        catalog.add(new PieceProduct("Клавиатура", Category.ELECTRONICS, 2490, 1));
        catalog.add(new PieceProduct("Мышь", Category.ELECTRONICS, 1290, 1));
        catalog.add(new DiscountProduct("Наушники", Category.ELECTRONICS, 3500, 1, 15));
        catalog.add(new PieceProduct("Кабель USB-C", Category.ACCESSORIES, 390, 1));
        catalog.add(new WeightProduct("Кофе в зернах", Category.FOOD, 1800, 1));
        catalog.add(new WeightProduct("Сыр", Category.FOOD, 950, 1));
        catalog.add(new DiscountProduct("Термокружка", Category.HOME, 1100, 1, 30));
        return catalog;
    }

    // добавление позиции, которую покупатель ввел на сайте.
    // при ошибке товар не добавляется, а оформление заказа продолжается
    static void addToOrder(Catalog catalog, Order order, String name, String amount) {
        try {
            Product p = catalog.createItem(name, amount);
            order.add(p);
            System.out.printf("Добавлено: %-15s %10.2f руб.  (%s)%n", p.getName(), p.getCost(), p.getDetails());
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (NumberFormatException e) {
            // NumberFormatException - наследник IllegalArgumentException,
            // поэтому он должен стоять раньше, иначе сюда не попадем
            System.out.println("Ошибка: \"" + amount + "\" не число, товар \"" + name + "\" не добавлен");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage() + ", товар \"" + name + "\" не добавлен");
        }
    }

    // карты покупателя пробуются по очереди, пока оплата не пройдет
    static boolean payOrder(Order order, List<BankCard> cards) {
        for (BankCard card : cards) {
            try {
                PaymentService.pay(order, card);
                System.out.printf("Заказ N %d оплачен картой %s, на карте осталось %.2f руб.%n",
                        order.getNumber(), card.getShortNumber(), card.getBalance());
                return true;
            } catch (PaymentException e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.printf("Не хватает %.2f руб., пробуем другую карту%n", e.getLack());
            } catch (OrderStateException e) {
                // с другой картой будет то же самое, поэтому перебор прекращается
                System.out.println("Ошибка: " + e.getMessage());
                return false;
            }
        }
        System.out.println("Заказ N " + order.getNumber() + " не оплачен: ни на одной карте не хватает денег");
        return false;
    }

    static Catalog loadCatalog(CatalogStorage storage) {
        if (storage.exists()) {
            try {
                Catalog catalog = storage.load();
                System.out.println("Каталог загружен из " + storage.getFile() + ", товаров: " + catalog.size());
                return catalog;
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Ошибка чтения " + storage.getFile() + ": " + e.getMessage());
            }
        }
        System.out.println("Используется каталог по умолчанию");
        Catalog catalog = createCatalog();
        saveCatalog(storage, catalog);
        return catalog;
    }

    // вызывается после каждого изменения каталога
    static void saveCatalog(CatalogStorage storage, Catalog catalog) {
        try {
            storage.save(catalog);
            System.out.println("Каталог сохранен в " + storage.getFile());
        } catch (IOException e) {
            System.out.println("Ошибка: каталог не сохранен: " + e.getMessage());
        }
    }

    static void printCatalog(Catalog catalog) {
        System.out.println("Каталог:");
        for (Product p : catalog.getAll()) {
            String unit = p instanceof WeightProduct ? "руб./кг" : "руб.";
            String discount = p instanceof DiscountProduct d ? "  скидка " + d.getDiscount() + "%" : "";
            System.out.printf("   %-15s %-16s %8.2f %s%s%n", p.getName(), p.getCategory().getTitle(), p.getPrice(), unit, discount);
        }
    }

    static void addProduct(Scanner in, Catalog catalog, CatalogStorage storage) {
        System.out.print("Вид товара (1 - штучный, 2 - весовой, 3 - со скидкой): ");
        String type = in.nextLine().trim();
        System.out.print("Название: ");
        String name = in.nextLine().trim();
        System.out.print("Категория (");
        for (Category c : Category.values()) {
            System.out.print(c.getTitle() + "; ");
        }
        System.out.print("): ");
        String category = in.nextLine().trim();
        System.out.print("Цена (для весового - за кг): ");
        String price = in.nextLine().trim();
        try {
            Product p;
            if (type.equals("1")) {
                p = new PieceProduct(name, Category.fromTitle(category), Double.parseDouble(price), 1);
            } else if (type.equals("2")) {
                p = new WeightProduct(name, Category.fromTitle(category), Double.parseDouble(price), 1);
            } else if (type.equals("3")) {
                System.out.print("Скидка, %: ");
                double discount = Double.parseDouble(in.nextLine().trim());
                p = new DiscountProduct(name, Category.fromTitle(category), Double.parseDouble(price), 1, discount);
            } else {
                System.out.println("Ошибка: нет вида товара " + type);
                return;
            }
            catalog.add(p);
            System.out.println("Товар \"" + p.getName() + "\" добавлен в каталог");
            saveCatalog(storage, catalog);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: цена и скидка должны быть числом, товар не добавлен");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage() + ", товар не добавлен");
        }
    }

    static void removeProduct(Scanner in, Catalog catalog, CatalogStorage storage) {
        System.out.print("Название товара: ");
        String name = in.nextLine().trim();
        try {
            catalog.remove(name);
            System.out.println("Товар \"" + name + "\" удален из каталога");
            saveCatalog(storage, catalog);
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        CatalogStorage storage = new CatalogStorage(CATALOG_FILE);
        Catalog catalog = loadCatalog(storage);
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("1 - показать каталог");
            System.out.println("2 - добавить товар");
            System.out.println("3 - удалить товар");
            System.out.println("4 - тестовый заказ (сценарий из ЛР7)");
            System.out.println("0 - выход");
            System.out.print("> ");
            String cmd = in.nextLine().trim();
            if (cmd.equals("1")) {
                printCatalog(catalog);
            } else if (cmd.equals("2")) {
                addProduct(in, catalog, storage);
            } else if (cmd.equals("3")) {
                removeProduct(in, catalog, storage);
            } else if (cmd.equals("4")) {
                try {
                    demoOrder(catalog);
                } catch (NoSuchElementException e) {
                    // мышь могли удалить из каталога
                    System.out.println("Ошибка: " + e.getMessage());
                }
            } else if (cmd.equals("0")) {
                break;
            } else {
                System.out.println("Нет такого пункта");
            }
        }
    }

    static void demoOrder(Catalog catalog) {
        // что покупатель ввел в корзину: название и количество (для весовых товаров - вес в кг)
        String[][] requests = {
                {"Клавиатура", "1"},
                {"Наушники", "2"},
                {"Кабель USB-C", "3"},
                {"Кофе в зернах", "0,75"},
                {"Кофе в зернах", "0.75"},
                {"Телевизор", "1"},
                {"Термокружка", "0"},
                {"Термокружка", "1"},
                {"сыр", "0.4"}
        };

        System.out.println("=== Оформление заказа N 1024 ===");
        Order order = new Order(1024);
        for (String[] r : requests) {
            addToOrder(catalog, order, r[0], r[1]);
        }
        System.out.println();

        List<PromoCode> codes = new ArrayList<>();
        codes.add(new PromoCode("TECH10", Category.ELECTRONICS, 10));
        codes.add(new PromoCode("COFFEE15", Category.FOOD, 15));
        codes.add(new PromoCode("CABLE15", Category.ACCESSORIES, 15));
        codes.add(new PromoCode("WINTER25", Category.HOME, 25));
        order.applyBestPromo(codes);
        ReceiptPrinter.print(order);
        System.out.println();

        List<BankCard> cards = new ArrayList<>();
        cards.add(new BankCard("2200123456781234", 5000));
        cards.add(new BankCard("2200987654325678", 25000));

        System.out.println("=== Оплата заказа N 1024 ===");
        payOrder(order, cards);
        System.out.println();

        System.out.println("=== Покупатель вспомнил про мышь после оплаты ===");
        Product mouse = catalog.createItem("Мышь", "1");
        try {
            order.add(mouse);
        } catch (OrderStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
            // оплаченный заказ не меняется, для мыши оформляется новый
            Order next = new Order(e.getOrderNumber() + 1);
            next.add(mouse);
            System.out.println("Мышь добавлена в новый заказ N " + next.getNumber());
            ReceiptPrinter.print(next);
            payOrder(next, cards);
        }
        System.out.println();

        System.out.println("=== Повторное нажатие кнопки \"Оплатить\" ===");
        payOrder(order, cards);
        System.out.println();

        System.out.println("=== Оплата пустого заказа ===");
        payOrder(new Order(1026), cards);
    }
}
