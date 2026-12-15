import java.util.Scanner;

public class Sum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a =5;
        int b =10;

        System.out.println("Enter val of a: ");
        a= sc.nextInt();
        System.out.println("Enter val of b: ");
        b= sc.nextInt();

        int sum = a+b;
        int mul=a*b;

        System.out.println("Sum= " +sum);
        System.out.println("Mul= " +mul);
    }
}
