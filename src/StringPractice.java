import java.util.Scanner;

public class StringPractice
{ public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String fname = "tony";
        String lname = "stark";
        String fullname= fname+"@"+lname;
        System.out.println(fullname.length());

        //CharAt
        for (int i = 0; i < fullname.length(); i++)
        {
            System.out.println(fullname.charAt(i));
        }

        if (fname.compareTo(lname) == 0) System.out.println("EQUAL");
        else System.out.println("NOT EQUAL");
    }
}

//Use .equals() when you want to check whether two strings contain the same text.