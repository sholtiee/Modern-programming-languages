package Practice3;

public class Task4 {

    public static void main(String[] args) {
        int m = 4;
        int n = 5;
        int[][] matrix = new int[m][n];
        // в столбце с номером j все элементы равны 5j
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = 5 * (j + 1);
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
