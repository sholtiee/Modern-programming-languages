package Practice3;

public class Task2 {

    public static void main(String[] args) {
        int[] a = {4, 9, 1, 7, 3, 9, 6};
        // сравниваем каждую пару элементов, i < j, поэтому номера уже по возрастанию
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.println("Номера одинаковых элементов: " + (i + 1) + " и " + (j + 1));
                }
            }
        }
    }
}
