import java.util.*;
public class sum_of_odd_numbers_in_array_using_recursion {
    public static int sumodd(int[] arr,int index)
    {
        if(index==arr.length)
        {
            return 0;
        }
        if(arr[index]%2!=0)
        {
            return arr[index]+sumodd(arr, index+1);
        } 
        else{
            return sumodd(arr,index+1);
        }
       }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(sumodd(arr, 0));
    }
}
