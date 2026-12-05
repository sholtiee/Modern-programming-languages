package ru.urfu.shop.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.shop.model.Category;
import ru.urfu.shop.model.DiscountProduct;
import ru.urfu.shop.model.PieceProduct;
import ru.urfu.shop.model.Product;
import ru.urfu.shop.model.WeightProduct;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// хранение каталога в CSV-файле (библиотека Apache Commons CSV).
// одна строка - один товар: вид, название, категория, цена, скидка.
// количество и вес не храним, в каталоге у всех товаров образец 1 шт. или 1 кг
public class CatalogStorage {

    private static final String[] HEADER = {"type", "name", "category", "price", "discount"};

    private Path file;

    public CatalogStorage(Path file) {
        this.file = file;
    }

    public Path getFile() {
        return file;
    }

    public boolean exists() {
        return Files.exists(file);
    }

    public Catalog load() throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(HEADER)
                .setSkipHeaderRecord(true)
                .get();
        Catalog catalog = new Catalog();
        try (Reader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            for (CSVRecord r : format.parse(in)) {
                catalog.add(toProduct(r));
            }
        }
        return catalog;
    }

    public void save(Catalog catalog) throws IOException {
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        // заголовок CSVPrinter запишет сам
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(HEADER)
                .get();
        try (Writer out = Files.newBufferedWriter(file, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(out, format)) {
            for (Product p : catalog.getAll()) {
                String type = "piece";
                String discount = "";
                if (p instanceof WeightProduct) {
                    type = "weight";
                } else if (p instanceof DiscountProduct d) {
                    type = "discount";
                    discount = String.valueOf(d.getDiscount());
                }
                printer.printRecord(type, p.getName(), p.getCategory().name(), p.getPrice(), discount);
            }
        }
    }

    // строка файла -> товар. если в файле ошибка, конструктор товара
    // или parseDouble выбросят IllegalArgumentException
    private Product toProduct(CSVRecord r) {
        String type = r.get("type");
        String name = r.get("name");
        Category category = Category.valueOf(r.get("category"));
        double price = Double.parseDouble(r.get("price"));
        switch (type) {
            case "piece":
                return new PieceProduct(name, category, price, 1);
            case "weight":
                return new WeightProduct(name, category, price, 1);
            case "discount":
                double discount = Double.parseDouble(r.get("discount"));
                return new DiscountProduct(name, category, price, 1, discount);
            default:
                throw new IllegalArgumentException("неизвестный вид товара \"" + type + "\" в строке " + r.getRecordNumber());
        }
    }
}
