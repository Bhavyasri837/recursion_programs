import java.util.*;
public class max_value_in_an_array_using_recursion {
    public static int max(int[] arr,int i)
    {
        int max=arr[0];
        if(i==arr.length-1)
        {
            return arr[1];
        }
         int maxnum = max(arr, i + 1);
        return Math.max(arr[i], maxnum);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(max(arr,0));
    }
    
}
