class Missno
{
    public static void main(String args[])
    {
        int[] a={1,2,3,5,6,7};
        int i=0;int j=0;
        for(int z=1;z<=a[a.length-1];z++)
        {
            i^=z;
        }
        for(int k:a)
        {
            j^=k;
        }

        int fin=i^j;

        System.out.println(fin);

    }
}