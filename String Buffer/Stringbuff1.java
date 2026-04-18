import java.util.*;
class Stringbuff1
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        StringBuffer sb=new StringBuffer();
        System.out.println("Enter a string :");
        sb.insert(0, sc.next());
        StringBuffer sb2=new StringBuffer(sb);
        sb2.reverse();
        if(sb.toString().equals(sb2.toString()))
        {
            System.out.println("PAlindrome");
        }
        else
        {
            System.out.println("Not a palindrome");
        }
        System.out.print(sb+","+sb2);
    }
}