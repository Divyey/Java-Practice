import java.util.Scanner;

public class MaxNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        System.out.println("Enter val of a: ");
        num1 = sc.nextInt();
        System.out.println("Enter val of b: ");
        num2 = sc.nextInt();

        if(num1>num2){
            System.out.println("Num1 is greater than num2");
        }
        else if (num1==num2){
            System.out.println("Num1 is equals to num2");
        }
        else{
            System.out.println("Num1 is less than num2");
        }
    }
}
