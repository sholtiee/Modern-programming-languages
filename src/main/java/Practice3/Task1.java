package Practice3;

public class Task1 {

    public static void main(String[] args) {
        int[] a = {5, 8, 3, 10, 7, 2, 9, 4};
        System.out.println("Четные числа по возрастанию индексов:");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
        System.out.println("Нечетные числа по убыванию индексов:");
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] % 2 != 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }
}
