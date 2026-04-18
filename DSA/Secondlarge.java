class Secondlarge
{
    public static void main(String args[])
    {
        int[] arr={10,5,20,40,30,60,10,14,9};
        int lar =arr[0];
        int sec =0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>lar)
            {
                sec=lar;
                lar=arr[i];
            }
            else if(arr[i]< lar && arr[i]>sec)
            {
                sec=arr[i];
            }
        }
        System.out.println(sec);
    }
}