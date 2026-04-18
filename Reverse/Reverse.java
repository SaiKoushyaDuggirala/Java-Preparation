import java.util.*;
public class Reverse
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string : ");
        String a=sc.next();
        String s="";
        for(int i=a.length()-1;i>=0;i--)
        {
            s+=a.charAt(i);
        }
        System.out.println(s);

        if(s.equals(a))
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not");
        }
    }

}