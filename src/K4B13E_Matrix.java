public class K4B13E_Matrix {

    public static void main(String[] args) {

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);

        int[][] matrix = new int[rows][cols];

        // Fill matrix
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                matrix[r][c] = 10000 + r * 100 + c;
            }
        }

        // Print matrix
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                System.out.print(matrix[r][c] + "  ");
            }
            System.out.println();
        }
    }
}

// Error: n and m were declared as arrays instead of integers, and the required command-line arguments were missing in IntelliJ.
//
// Run (steps if error)
// Edit configuration
// Enter Program arguments >> Find the field named Program arguments
// Enter with spaces : 3 4
// now >> RUN