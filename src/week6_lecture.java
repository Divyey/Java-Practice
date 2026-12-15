public class week6_lecture 
{
    public static void main(String[] args) {
        int [] array = new int[5]; //Initialize
        array= new int[]{5, 6, 7};
        convert_string(array);
    }
    static void convert_string(int[] array)
    {
        String result="";
        result=result+"[";

        for (int i = 0; i < array.length; i++) {
            result = result + array[i];
            if (i < array.length) {
                result+=",";
            }
        }
        result += "]";
        System.out.println(result);
    }
}
