
import java.util.HashMap;

class Frequency
{
    public static void main(String args[])
    {
        int[] a={1,2,3,4,5,6,1,2,3,4,6,6,6,6,6,3,2,1};
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i:a)
        {
            h.put(i,h.getOrDefault(i,0)+1);
        }

        for(int i:h.keySet())
        {
            System.out.println(i+" : "+h.get(i));
        }
    }
}