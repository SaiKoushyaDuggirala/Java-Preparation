import java.util.*;
class Dup
{
    public static void main(String args[])
    {
        int[] a={1,2,3,4,5,1,2,1,4,2,4,2,4,5};
        HashSet<Integer> hs=new HashSet<>();
        for(int i:a)
        {
            hs.add(i);
        }
        for(int i:hs)
        {
        System.out.println(i);
        }
    }
}