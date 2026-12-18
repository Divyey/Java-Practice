// 2D Array Copy - CLONING ROW COPY (TYPE 2)

public class K4B19E_Copy_2D_Array_2 {

    // Method to print the array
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

        // Clone each row
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i].clone();
        }
        //Independent rows
        //    Creates new inner arrays.
        //    Copies the values.
        //    Changing an element affects only the modified array.
        a[1][1] = 0;

        System.out.println(atos(a, "array a"));
        System.out.println(atos(b, "array b"));
    }
}
