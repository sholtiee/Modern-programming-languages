package ru.urfu.shop.service;

import ru.urfu.shop.model.Category;

// условия возврата товара надлежащего качества в магазине
public class ReturnPolicy {

    // сколько дней после получения можно вернуть товар
    public static int getReturnDays(Category category) {
        return switch (category) {
            case FOOD -> 0;
            case ELECTRONICS -> 14;
            case ACCESSORIES, HOME -> 30;
        };
    }

    public static boolean canReturn(Category category, long daysAfterReceive) {
        int limit = getReturnDays(category);
        return limit > 0 && daysAfterReceive <= limit;
    }
}
