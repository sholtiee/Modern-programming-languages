package Practice3;

public class Task3 {

    // Формирует массив B, где Bk = A1 + A2 + ... + Ak
    static int[] prefixSums(int[] a) {
        int[] b = new int[a.length];
        int sum = 0;
        for (int k = 0; k < a.length; k++) {
            sum += a[k];
            b[k] = sum;
        }
        return b;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = prefixSums(a);
        for (int k = 0; k < b.length; k++) {
            System.out.println("B" + (k + 1) + " = " + b[k]);
        }
    }
}
