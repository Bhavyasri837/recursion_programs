import java.util.*;
public class creating_array_using_recursion {
    public static void createarray(int[] arr,int index,Scanner sc)
    {
        if(arr.length==index)
        {
            return;
        }
        arr[index]=sc.nextInt();
        createarray(arr, index+1, sc);
    }
    public static void printArray(int[] arr, int index) {
        if (index == arr.length) {
            return;
        }
        System.out.println("Element at index " + index + ": " + arr[index]);
        printArray(arr, index + 1);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];        
        createarray(arr, 0, sc); 
        System.out.println("\nArray elements are:");
        printArray(arr, 0); 
    }
    
}
