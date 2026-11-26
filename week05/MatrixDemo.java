package week05;

/** Iterates over a rectangular matrix and builds its transpose. */
public class MatrixDemo {
    public static void main(String[] args) {
        int[][] scores = {{7, 8, 9}, {4, 6, 8}};
        print(scores);
        for (int row = 0; row < scores.length; row++) {
            int total = 0;
            for (int score : scores[row]) total += score;
            System.out.println("Row " + row + " total: " + total);
        }
        System.out.println("Transposed:");
        print(transpose(scores));
    }

    static int[][] transpose(int[][] source) {
        if (source.length == 0) return new int[0][0];
        int columns = source[0].length;
        for (int[] row : source) if (row.length != columns) throw new IllegalArgumentException("Expected a rectangular matrix");
        int[][] result = new int[columns][source.length];
        for (int r = 0; r < source.length; r++) for (int c = 0; c < columns; c++) result[c][r] = source[r][c];
        return result;
    }

    static void print(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) System.out.printf("%4d", value);
            System.out.println();
        }
    }
}
