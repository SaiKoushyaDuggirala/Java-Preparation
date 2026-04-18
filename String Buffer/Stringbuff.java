import java.util.*;
class Stringbuff
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        StringBuffer sb=new StringBuffer();
        System.out.println("Enter a string :");
        sb.insert(0,sc.next());
        sb.reverse();
        System.out.print(sb);
    }
}