class Revtypes
{
    public static void main(String args[])
    {
        String s="banana";
        String s1="";

        for(char c:s.toCharArray())
        {

            s1=c+s1;
        }
        System.out.println(s1);


        StringBuffer sb=new StringBuffer("jana nayagan");
        sb.reverse();
        System.out.println(sb);

        
    }
}