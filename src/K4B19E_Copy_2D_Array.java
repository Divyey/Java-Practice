// 2D Array Copy - SHALLOW COPY (TYPE 1)
public class K4B19E_Copy_2D_Array {

    // Method to print the 2D array
    static String atos(int[][] array, String arrayName) {

        String output = arrayName + ":\n";

        for (int i = 0; i < array.length; i++) {
            output += "[";

            for (int j = 0; j < array[i].length; j++) {
                output += " " + array[i][j] + " ";
            }

            output += "]\n";
        }

        return output;
    }

    public static void main(String[] args) {

        int[][] a = {
                {22, 45, 57, 33},
                {64, 28, 19},
                {},
                {97},
                {88, 73, 44, 35, 84}
        };

        int[][] b = new int[5][];

        // Shallow copy
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        //Shared rows
        //    Copies references.
        //    Both arrays point to the same inner rows.
        //    Changing an element affects both arrays.

        a[1][1] = 0;

        System.out.println(atos(a, "array a"));
        System.out.println(atos(b, "array b"));
    }
}
