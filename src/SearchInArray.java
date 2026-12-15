import java.util.Scanner;

public class SearchInArray {
    public static void main() {
        // method (search val, arr)
        int [] arr = {1,2,3,5,7,9};

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter element to search in array: ");
        int val = sc.nextInt();
        search(val,arr);
    }

    static void search(int value, int[] array) {
        for (int i = 0; i < array.length; i++) {
//            int count=0;
            if (value == array[i])
                System.out.println("Value EXISTS");
//            else
//                System.out.println("Value DOESN'T EXIST");
        }
    }
}
