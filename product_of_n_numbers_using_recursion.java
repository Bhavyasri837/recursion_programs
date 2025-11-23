import java.util.*;
 public class product_of_n_numbers_using_recursion {
    public static int product(int n)
    {
        if(n==1){
            return 1;
        }
        else{
    return n*product(n-1);
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(product(n));
    }
}

