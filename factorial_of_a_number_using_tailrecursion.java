import java.util.*;
public class factorial_of_a_number_using_tailrecursion {
    public static int fact(int n,int num)
    {
        if(n==0)
        {
            return num;
        }
        return fact(n-1,n*num);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=sc.nextInt();
        System.out.println(fact(n,num));
    }
}
