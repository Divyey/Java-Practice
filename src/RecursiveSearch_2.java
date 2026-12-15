public class RecursiveSearch_2
{
    public static void main(String[] args)
    {
        int myarray[]= {1,4,5,9,12,15,22};
        int value=5;

        System.out.println("iterative:");
        System.out.println(searchIterative(myarray,value));
        System.out.println();
        System.out.println("recursive:");
        System.out.println(searchRecursive(myarray,value));
    }
    static int searchIterative (int [] array, int value){
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) return i;
        }
        return -1;
    }

    static int searchRecursive(int [] array, int value) {
        return searchRecursive(array,value,0, array.length-1);
    }

    static int searchRecursive(int [] array, int value, int min, int max){

        System.out.println("searchRecursive("+value+","+min+","+max+")");

        if (min==max)
            if (array[min]==value) {
                return min;
            } else {
                return -1;
            }
        int middle=(min+max)/2;
        if (value <= array[middle])
            return searchRecursive(array,value,min,middle);
        else return searchRecursive(array,value,middle+1,max);
    }
}