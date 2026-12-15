import java.util.Scanner;

public class Multi_Dimention_Array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value for rows: ");
        int rows = sc.nextInt();

        System.out.println("Enter value for columns: ");
        int cols = sc.nextInt();

        System.out.println("Enter value for Matrix:");

        int[][] numbers = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter element to search: ");
        int x = sc.nextInt();

        // Search
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (x == numbers[i][j]){
                    System.out.println("MATRIX POSTION= ["+i+"],["+j+"]");
                    found = true;
//                    break;
                }
            }
        }
        if(!found){
            System.out.println("DOESNT EXIST IN MATRIX -------------");
        }
    }
}