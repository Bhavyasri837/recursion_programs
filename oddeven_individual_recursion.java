import java.util.*;
public class oddeven_individual_recursion{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); 
        System.out.println(iseven(n));
        System.out.println(isodd(n));
    }
    public static boolean iseven(int n)
    {
        if(n==0)
        {
            return true;
        }
        return isodd(n-1);
    }
    public static boolean isodd(int n)
    {
        if(n==0)
        {
            return false;
        }
        return iseven(n-1);
    }
}
