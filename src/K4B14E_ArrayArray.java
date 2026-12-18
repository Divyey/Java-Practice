// To demonstrate jagged arrays in Java, where each row of a two-dimensional array can have a different number of elements.
import java.util.Scanner;

public class K4B14E_ArrayArray
{
    public static void main() {
        Scanner sc=new Scanner(System.in);

        int[][] array = {
                {22, 45, 57, 33},
                {64, 28, 19},
                {},
                {97},
                {88, 73, 44, 35, 84}
        };
        System.out.println("number of rows " + array.length); // get no of rows
        //outer loop-This loop goes through all 5 rows.
        for (int i = 0; i < array.length; i++)
        {
            System.out.print(i + " [" + array[i].length + "] : ");
            for (int j = 0; j < array[i].length; j++)           //This prints all elements in the current row.
            {
                System.out.print(array[i][j] +" ");
            }
            System.out.println();
        }
    }
}
