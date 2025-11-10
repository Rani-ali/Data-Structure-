import java.util.*;
//prefix method//

public class Maxsubsum{

    public static void Maxsubsum(int numbers[])
    {  int start,end;
        int Maxsum=0;
        int currsum=0;
        int prefix []= new int[numbers.length];
 
        prefix[0]=numbers[0];
        for(int i=1;i<prefix.length;i++)
        {
            prefix[i]=prefix[i-1]+numbers[i];
        }
          currsum=0;
        for( int i=0;i<numbers.length;i++)
        {  start=i;
          for( int j=i;j<numbers.length;j++){
           end=j;

           currsum= start==0? prefix[end]:prefix[end]-prefix[start-1];
           if(Maxsum<currsum)
           {
            Maxsum=currsum;
           }
          }
        }

        
     System.out.println("maxsum="+ Maxsum);

    }

    public static void main(String args[])
    {
        int nums[]={1,-1,6,-1,3};
        Maxsubsum(nums);
    }
}