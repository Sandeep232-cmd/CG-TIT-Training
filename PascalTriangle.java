public class PascalTriangle {
    public static void main(String[] args) {
        int rows = 5;
        int[][] p = new int[rows][];

        for (int r = 0; r < rows; r++) {
            p[r] = new int[r + 1];

            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r)
                    p[r][c] = 1;
                else
                    p[r][c] = p[r-1][c-1] + p[r-1][c];

                if (c > 0)
                    System.out.print(" ");
                System.out.print(p[r][c]);
            }
            System.out.println();
        }
    }
}
