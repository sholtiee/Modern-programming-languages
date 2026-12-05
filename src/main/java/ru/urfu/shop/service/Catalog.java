package ru.urfu.shop.service;

import ru.urfu.shop.model.DiscountProduct;
import ru.urfu.shop.model.PieceProduct;
import ru.urfu.shop.model.Product;
import ru.urfu.shop.model.WeightProduct;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

// каталог магазина. для каждого товара хранится образец: 1 штука или 1 кг
public class Catalog {

    private Map<String, Product> samples = new LinkedHashMap<>();

    public void add(Product sample) {
        samples.put(sample.getName().toLowerCase(), sample);
    }

    public void remove(String name) {
        if (samples.remove(name.toLowerCase()) == null) {
            throw new NoSuchElementException("товара \"" + name + "\" нет в каталоге");
        }
    }

    public int size() {
        return samples.size();
    }

    public List<Product> getAll() {
        return new ArrayList<>(samples.values());
    }

    // поиск без учета регистра, как в строке поиска на сайте
    public Product find(String name) {
        Product p = samples.get(name.toLowerCase());
        if (p == null) {
            throw new NoSuchElementException("товара \"" + name + "\" нет в каталоге");
        }
        return p;
    }

    // позиция заказа по тому, что ввел покупатель.
    // amount - количество штук или вес в кг, строкой, как пришло с сайта.
    // NumberFormatException - amount не число,
    // IllegalArgumentException - число, но недопустимое (проверка в конструкторе товара)
    public Product createItem(String name, String amount) {
        Product sample = find(name);
        if (sample instanceof WeightProduct) {
            double weight = Double.parseDouble(amount);
            return new WeightProduct(sample.getName(), sample.getCategory(), sample.getPrice(), weight);
        }
        int count = Integer.parseInt(amount);
        if (sample instanceof DiscountProduct d) {
            return new DiscountProduct(sample.getName(), sample.getCategory(), sample.getPrice(), count, d.getDiscount());
        }
        return new PieceProduct(sample.getName(), sample.getCategory(), sample.getPrice(), count);
    }
}
