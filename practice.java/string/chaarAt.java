public class chaarAt{


    public static boolean palindrome(String str)
    {  
        int n; n=str.length();
        for(int i=0;i<n/2;i++)
        {
            if(str.charAt(i)!=str.charAt(n-1-i))
            {
                return false;
            }
        }
        return true;
    }
    public static float path(String str)
    {
        int x=0,y=0; 
        for(int i=0;i<str.length();i++)
        {
           char dir=str.charAt(i);
           if(dir=='E')
           {
            x++;
           }
           else if(dir=='W')
           {
            x--;
           }
           else if(dir=='N')
           {
            y++;
           }
           else
           {
            y--;
           }
        }

       int x2=x*x;
       int y2=y*y;
       return  (float)Math.sqrt(x2+y2);
    }
    //compare to  function
     public static void
    public static void main(String args[])
    {
        String name="WNEENESENNN";
       // System.out.print(name.charAt(0));
      System.out.print(path(name));
    }
}