import java.util.*;
public class LCM_of_two_numbers_using_recursion {
    static int gcd(int a,int b)
    {
        if(b==0)
        {
            return a;
        }
        return gcd(b,a%b);
    }
   public static void main(String args[])
   {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int g=gcd(a, b);
    int lcm=(a*b)/g;
    System.out.println(lcm);

   } 
}
