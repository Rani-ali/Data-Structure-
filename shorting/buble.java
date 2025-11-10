
     
import java.util.*;
public class buble{

    public static void bubble(int n[])
    {
        int i,j;
        int swaps;
        
        for(i=0;i<n.length-1;i++)
        {    swaps=0;
            for(j=0;j<n.length-1-i;j++)
            {
                if(n[j+1]<n[j])
                {  
                   int temp;
                   temp=n[j];
                   n[j]=n[j+1];
                   n[j+1]=temp;
                  swaps++;
                } 
                
            }
            if(swaps==0)
                {
              System.out.println("array is alraedy shorted breaking");
                 
            break;
            }
            
        }
            for(i=0;i<n.length;i++)
             {
        System.out.print(n[i] + " ");
      }
    }
             
           
        
      public static void main(String args[])
    {
        int n[]={1,2,3,4,5};
        bubble(n);
    }
}