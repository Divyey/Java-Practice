import java.util.Arrays;
import java.util.Scanner;

public class Main
{
    public static void main(String args [])
    {
        Scanner sc = new Scanner(System.in);

//        System.out.println("Hello World");
//        String name ="Divyey";
//        String dude = name;
//        System.out.println(name);
//        System.out.println(dude);
//
//        System.out.println("=================");
//
//        String name1="Divyey";
//        String name2 ="Arora";
//        String fname= name1+" "+name2;
//        System.out.println(fname);

//        System.out.println(name1.substring(0,4));
//        System.out.println(name1.substring(3,6));

        //Arrays
        int age=25;
        int phy=97;
        int chem=90;
        int bio=80;
        int [] marks = new int[3];

        marks[0]=97;
        marks[1]=90;
        marks[2]=85;

        System.out.println(marks[0]); //print phy marks
        System.out.println(marks.length);

        Arrays.sort(marks);



    }
}

// fori
// sout
// psvm