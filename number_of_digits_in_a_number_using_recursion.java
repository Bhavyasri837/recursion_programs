import java.util.*;
public class number_of_digits_in_a_number_using_recursion {
    public static int countdigits(int n)
    {
        int count=0;
        if(n<=0)
        {
            return 0;
        }
        return 1+countdigits(n/10);
}    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(countdigits(n));
    }  
}
