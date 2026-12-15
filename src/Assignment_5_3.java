import java.util.Scanner;

public class Assignment_5_3
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int f = sc.nextInt();
        int n = sc.nextInt();

        if (f == 1) {

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if ((i + j) % 2 == 1) {
                        System.out.print("X");
                    } else {
                        System.out.print(".");
                    }

                }
                System.out.println();
            }

        } else if (f == 2) {

            int c = n / 2;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (Math.abs(i - c) + Math.abs(j - c) <= c) {
                        System.out.print("X");
                    } else {
                        System.out.print(".");
                    }

                }
                System.out.println();
            }
        }
    }
}