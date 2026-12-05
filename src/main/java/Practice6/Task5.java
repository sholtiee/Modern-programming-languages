package Practice6;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Наследование у записей ограничено:
 * record PromoCode(...) extends Product - не скомпилируется, запись уже неявно
 * наследует java.lang.Record, а в Java можно наследовать только один класс;
 * class SuperPromo extends PromoCode - тоже не скомпилируется, запись всегда final.
 * Интерфейсы запись реализовывать может. PromoCode реализует Comparable<PromoCode>,
 * поэтому список промокодов покупателя сортируется встроенным Collections.sort().
 */
public class Task5 {

    static void printCodes(List<PromoCode> codes) {
        for (PromoCode p : codes) {
            System.out.printf("%-10s %-16s %3d%%%n", p.code(), p.category().getTitle(), p.percent());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Родительский класс PromoCode: " + PromoCode.class.getSuperclass().getName());
        System.out.println("PromoCode final: " + Modifier.isFinal(PromoCode.class.getModifiers()));
        System.out.println();

        // промокоды, которые есть в личном кабинете покупателя
        List<PromoCode> codes = new ArrayList<>();
        codes.add(new PromoCode("TECH10", Category.ELECTRONICS, 10));
        codes.add(new PromoCode("COFFEE15", Category.FOOD, 15));
        codes.add(new PromoCode("HOME5", Category.HOME, 5));
        codes.add(new PromoCode("CABLE15", Category.ACCESSORIES, 15));
        codes.add(new PromoCode("WINTER25", Category.HOME, 25));

        System.out.println("Как выданы:");
        printCodes(codes);

        Collections.sort(codes);
        System.out.println("По возрастанию скидки:");
        printCodes(codes);

        // в личном кабинете самые выгодные промокоды показываются первыми
        codes.sort(Collections.reverseOrder());
        System.out.println("По убыванию скидки:");
        printCodes(codes);

        System.out.println("Самый большой процент: " + Collections.max(codes));
    }
}
