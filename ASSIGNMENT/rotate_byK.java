import java.util.*;
public class rotate_byK{
    public static void rotate()
    {
         int numbers[]={1,2,3,4,5,6,7};
       int target;
      System.out.println("enter target");
       Scanner sc=new Scanner(System.in);
      target= sc.nextInt();

    for( int i=target;i<numbers.length;i++)
    {
        System.out.print(numbers[i] + " ");
    }
    for(int i=0;i<target;i++)
    {
        System.out.print(numbers[i] + " ");
    }
    }
  
    public static void krotate(int num[],int k)
    {   int n=num.length;
       k=k%n;//handle k>n
      reverse(num,0,n-1);
      reverse(num,0,k-1);
      reverse(num,k,n-1);

    //helper functilon
     public static void reverse(int num[] ,int start ,int end){
      int temp;
     while(start<end)
     {
      temp=num[start];
      num[start]=num[end];
      num[end]=temp;

      start++;
      end--;

     }
   }
     int start =0;
     int end =num.length-1;
     int mid;
     for(i=0;i<num.length;i++)
     {  mid=(start+end)/2;
     while(satart<end)
     {   
        if(num[mid]==k)
        {
          return target;
        }
        else if(num[mid]>k)
        {
          end--;
        }
        else
        {
          start++;
        }
      
     }
    }
   }


  
public static void main(String args[])
{  
    int k;
    int num[]={1,2,3,4,5,6,7};
    System.out.print("ennter target");
    Scanner sc=new Scanner(System.in);
    k=sc.nextInt();

    krotate(num,k);
    for(int i=0;i<num.length;i++)
    {
      System.out.print(num[i] + " ");

    }
    
}
}
