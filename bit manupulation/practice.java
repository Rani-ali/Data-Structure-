import java.util.*;
public class practice{
    /*
   public static int linear( int arr[],int key)
   { boolean found=false;
    for(int i=0;i<arr.length;i++)
    {
        if(arr[i]==key)
        {
            found=true;
            return i;
        }
    }
    return -1;
   }*/


/*    public static boolean priime(int n)
    {  boolean prime=false;
        for(int i=2;i<Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
               return prime=true;
            }
        }
        return false;
    }*/
   /*
   public static int Binarysearch(int arr[], int key)
   {
     int start = 0;
     int end=arr.length-1;
     int mid;
     while(start<=end)
     {
        mid=(start+end)/2;
        if(arr[mid]==key)
        {
            return mid;
        }
        else if (arr[mid]<key)
        {
            start=mid+1;
        }
        else{
            end=mid-1;
        }
     }
    
    return -1;
   }*/
  public static void change(int arr[])
  {
    int start=0;
    int end=arr.length-1;
    while(start<end)
    { 
        int temp;
        temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
        start++;
        end--;
      
        
    }
  }

  public static void convert (int arr[])

  {

   
    int temp;
    int start = 0;
    int end = arr.length-1;
    while(start<end)
    {
        temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
  }

   public static void empty(int arr[],int n)
   {
      int arr2[]=new int[n];
      int j=n;
      for(int i=0;i<n;i++)
      {
        arr2[n-i-1] = arr[i];
        j--;
      }
      for(int k= 0;k<n;k++)
      {
        System.out.print(arr2[k]);
        System.out.print(" ");
      }
   }
   public static void Maxsum(int arr[],int n)
   {

    int Maxsum =0;
    int cursum = 0;
    int prefix[] = new int[n];
    prefix[0] = arr[0];
    int start,end;
    //calculate prefix;

    for(int i=1;i<arr.length;i++)
    {
      prefix[i] = prefix[i-1]+arr[i];
    }
    for(int i=0;i<prefix.length;i++)
    {
      System.out.print(prefix[i]);
    }
    System.out.println();

    for(int i =0;i<arr.length;i++)
    {
      start = i;
      for(int j=i;j<arr.length;j++)
      {
        end =j;

        cursum = start==0?prefix[end]:prefix[end]-prefix[start-1];
      

      if(Maxsum<cursum)
      {
        Maxsum = cursum;
       }
      }
    }
     
    System.out.print(Maxsum);
    }
    
    public static int kadan(int arr[])
    {
      int cursum =0;
      int Maxsum=0;
      for(int i=0;i<arr.length;i++)
      {
        cursum+=arr[i];
        if(cursum<0)
        {
          cursum=0;
        }

        Maxsum = Math.max(cursum,Maxsum);
      }
      return Maxsum;
    }

    public static int trap_water(int height[] , int n)
    {
       int waterlevel = 0;
       int trapwater = 0;
       int maxleft[] = new int[n];
       int maxright[] = new int [n];

       maxleft[0] = height[0];
       for(int i=1;i<height.length;i++)
       {
        maxleft[i] = Math.max(height[i],maxleft[i-1]);
       }
       maxright[n-1] = height[n-1];
       for(int j= n-2; j>=0;j--)
       {
        maxright[j] = height[j+1];
       }
       for(int i=0;i<n;i++)
       {
        waterlevel =Math.min(maxleft[i],maxright[i]);
       }

       for(int i =0;i<n;i++)
       {
        trapwater+=(waterlevel-height[i]);
       }
       return trapwater;
    }

    public static int stock(int price[])
    {
      int buy = Integer.MAX_VALUE;
      int Maxprofit =0;
      int profit;
      for(int i=0;i<price.length;i++){
      if(price[i]>buy)
      {
        profit = price[i]-buy;
        Maxprofit = Math.max(profit ,Maxprofit);
      }
      else{
        buy = price[i];
      }
     
    }
     return Maxprofit;
    }
   
   public static void main(String args[])
   {
      int arr[] = {7,1,5,3,6,4};
     
      System.out.print(stock(arr));
    
     
   }
}


