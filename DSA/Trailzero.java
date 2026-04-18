class Trailzero
{
    public static void main(String args[])
    {
       int a[]= {0,1,0,3,12};
       int i=0,j=0;
       while(j<a.length)
       {
            if(a[i]==0 && a[j]==0)
            {
                j++;
            }
            else if(a[i]==0 && a[j]!=0)
            {
                a[i]=j;
                a[j]=0;
            }
            else if(a[i]!=0 && a[j]==0)
            {
                i++;
                j++;
            }
            else
            {
                i++;
            }
       }
       for(int x:a)
       {
        System.out.print(x);
       }
       
    }
}