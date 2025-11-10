import java.util.*;
public class kadanes{
    public static void kadane(int num[])
    {
        int currsum=0;
        int max=-1;
        int i;
        for(i=0;i<num.length;i++){
            currsum+=num[i];
            if(currsum<0)
            {
                currsum=0;

            }
           //*max=Math.max(currsum,max);*/
          
          
       if(currsum>max)
       {
        max=currsum;
         System.out.println("index="+ i +" " );
        }
       }
       System.out.print("maxsum =" + max);
    }

    public static void main(String args[])
    {
        int  numbers[]={-2,-3,-4,-1,-2,-1,-5,-3};
        kadane(numbers);
    }
}