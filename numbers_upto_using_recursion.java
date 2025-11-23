import java.util.*;
public class numbers_upto_using_recursion{
    public static int numbers(int n)
    {
        if(n>10||n==0)
        {
            System.out.println("Stop");
            return 0;
        }
        System.out.println(n);
        return numbers(n-1);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(numbers(n));
    }
}
