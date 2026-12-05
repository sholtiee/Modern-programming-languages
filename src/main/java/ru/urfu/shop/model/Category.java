package ru.urfu.shop.model;

// категории товаров в магазине
public enum Category {
    ELECTRONICS("Электроника"),
    FOOD("Продукты"),
    ACCESSORIES("Аксессуары"),
    HOME("Товары для дома");

    // название, которое видит покупатель на сайте
    private final String title;

    Category(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    // поиск категории по названию, которое ввел покупатель
    public static Category fromTitle(String title) {
        for (Category c : values()) {
            if (c.title.equalsIgnoreCase(title)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Нет категории " + title);
    }
}
