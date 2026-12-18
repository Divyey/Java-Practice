import java.util.Arrays;
import java.util.Scanner;

// COMPARE 1-D ARRAY

public class K4B17E_ArrayEq_1_dim
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[4];
        int[] b = new int[4];

        boolean eq = false;

        // wrong
//        eq = (a == b);
//        System.out.println("wrong: identical = " + eq);

        //correct
        eq = Arrays.equals(a, b);
        System.out.println("Identical = " + eq);

        sc.close();
    }
}