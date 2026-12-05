package ru.urfu.shop.model;

// промокод на скидку для товаров одной категории
public record PromoCode(String code, Category category, int percent) implements Comparable<PromoCode> {

    public PromoCode {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Не указан код");
        }
        if (category == null) {
            throw new IllegalArgumentException("Не указана категория");
        }
        if (percent < 1 || percent > 50) {
            throw new IllegalArgumentException("Скидка по промокоду должна быть от 1 до 50%");
        }
    }

    // скидка по промокоду для одной позиции, на другие категории не действует
    public double getDiscount(Product p) {
        if (p.getCategory() != category) {
            return 0;
        }
        return p.getCost() * percent / 100;
    }

    // промокоды сравниваются по проценту скидки, при равном проценте - по коду
    @Override
    public int compareTo(PromoCode other) {
        int res = Integer.compare(percent, other.percent);
        if (res == 0) {
            res = code.compareTo(other.code);
        }
        return res;
    }
}
