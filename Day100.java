public class Day100 {
    public static void main(String[] args) {
        int[][] matrix = {
            {0, 50, 60, 23, 1},
            {50, 0, 23, 1, 60},
            {60, 23, 0, 1, 50},
            {23, 1, 1, 0, 60},
            {1, 60, 50, 60, 0}
        };

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
