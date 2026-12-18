import java.util.StringTokenizer;

public class StringTokenizer_1
{
    public static void main() {

        System.out.println("========= Constructor 1 – Default constructor =========");
        String s1 = "This is a string";
        StringTokenizer st1 = new StringTokenizer(s1);

        while(st1.hasMoreTokens())
        {
            System.out.println(st1.nextToken());
        }


        System.out.println("========= Constructor 2 – Custom delimiters =========");


        String s2 = "17, 25, 77; 34 19";
        StringTokenizer st2 = new StringTokenizer(s2, " ,;" );

        while(st2.hasMoreTokens())
        {
            System.out.println(st2.nextToken());
        }

        System.out.println("========= Constructor 3 – returnDelims =========");
        String s3 = "17, 25"; // 17 | , | _ | 25 ----> 4 tokens
        StringTokenizer st3 = new StringTokenizer(s3, " ,;", true);
//        StringTokenizer st3 = new StringTokenizer(s3, " ,;", false); //TRIAL

        while(st3.hasMoreTokens())
        {
            System.out.print(" | ");
            System.out.print(st3.nextToken());
        }
        System.out.print(" |");
        System.out.println();
    }
}

// next is K4B20E_TokenSum