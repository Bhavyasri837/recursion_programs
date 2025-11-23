import java.util.*;
public class reverse_of_a_sentence_using_recursion {
    public static void reverse(String s,int index)
    {
        if(index<0){
            return;
    }
    System.out.print(s.charAt(index));
    reverse(s, index-1);
}
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        reverse(s,s.length()-1);  
    }
}
