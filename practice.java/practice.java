import java.util.*;
public class practice{
    public static int Binary_search(int num[],int key)
    {
        int start=num[0];
        int end=num[num.length-1];
        int mid;
        while(start<=end)
        { mid=(start+end)/2;
            if(num[mid]==key)
            {
                return mid;
            }
            else if(num[mid]>key)
            {
                end--;
            }
            else{
                start=start+1;
            }  
        }
        return -1;
    }
     public static void  SubArray(int num[])
    {
        int i,j,k;
        for(i=0;i<num.length;i++)
        {
            for(j=i;j<num.length;j++)
            {
                for(k=i;k<=j;k++)
                {
                    System.out.print( num[k] +" ");
                }
                System.out.println();
            }
        }
    }

    public static void  reverse(int num[])
    {   int n=num.length;
       int start=0;
       int end=num.length-1;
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
    public static void Ereverse(int num[],int n)
    {
        int num2[]=new int[n];
        int j=n;
        for(int i=0;i<n;i++)
        {
            num2[j-1]=num[i];
            j--;
        }
       for (int i = 0; i < num.length; i++) {
            System.out.print(num2[i] + " ");
        }
    }
    public static void SumSub(int num[])
    {   
        int Maxsum=0;
        int currsum;
        int start;
        int end;
        int prefix[]=new int[num.length];
        prefix[0]=num[0];
        for(int i=1;i<num.length;i++)
        {
            prefix[i]=prefix[i-1]+num[i];
        }
         currsum=0;
        for(int i=0;i<num.length;i++)
        {  start=i;
        for(int j=i;j<num.length;j++)
        {
            end=j;
         currsum=start==0?prefix[end]:prefix[end]-prefix[start-1]; 

         if(currsum>Maxsum)
         {
            Maxsum=currsum;
         }  
        }
        }
         System.out.print(Maxsum);

        
    }

    public static void kadane(int num[])
    {
        int Maxsum=0;
        int currsum=0;
        for(int i=0;i<num.length;i++)
        {
          currsum+=num[i];
          if(currsum<0)
          {
            currsum=0;
          }
          if(currsum>Maxsum)
          {
            Maxsum=currsum;
          }
        }
      System.out.print(Maxsum);
    }
   
   public static int water(int height[])
   {
    int n=height.length;
    int Maxlb[]=new int[n];
     Maxlb[0]=height[0];
     for(int i=1;i<n;i++)
     {
        Maxlb[i]=Math.max(Maxlb[i-1],height[i]);
     }
     int Maxrb[]=new int[n];
     Maxrb[n-1]=height[n-1];
     for(int i=n-2;i>=0;i--)
     {
        Maxrb[i]=Math.max(height[i],Maxrb[i+1]);

     }


     int trapwater=0;
     int waterlavel;
     for(int i=0;i<n;i++)
     {
        waterlavel=Math.min(Maxlb[i],Maxrb[i]);
        trapwater+=waterlavel-height[i];
     }
     return trapwater;
   }
   public static int stock(int price[])
   {
    int Maxprofit=0;
    int buying_price=Integer.MAX_VALUE;
    int profit;
    int i=0;
    while(i<price.length)
    {    if(buying_price<price[i])
        {
        profit=price[i]-buying_price;
        Maxprofit=Math.max(profit,Maxprofit);
        }
        else{
            buying_price=price[i];
        }
      i++;  
    }
     return Maxprofit;
   }

   public static boolean find(int matrix[][] ,int key)
   {
    int row=0;
    int col=matrix[0].length-1;
    
     while(row<
     matrix.length && col>=0)
    {
       
        if(key==matrix[row][col])
        {
            System.out.print("key is found" + "(" + row +","+ col + ")");
            return true;
        }
        else if(key>matrix[row][col])
        {
            row++;
        }
        else{
            col--;
        }
    
    }
    return false;
   }

   public static int bs(int num[],int key)
   {
     int start=0;
     int end=num.length;
     int mid;
     while(start<=end)
     {
        mid=(start+end)/2;
        if(num[mid]==key)
        {
            return mid;
        }
        else if(num[mid]<key)
        {
            start=mid+1;
        }
        else{
            end =mid-1;
        }
     }
     return -1;
   }
   public static void sa(int num[])
   {
    int i,j,k;
     for(i=0;i<num.length;i++)
     {
        for(j=i;j<num.length;j++)
        {
            for(k=i;k<=j;k++)
            {
                System.out.print(num[k]+ " ");
            }
            System.out.println();
        }
     }
   }
   public static void r(int num[])
   {
     int temp;
      int start=0;
     int  end=num.length-1;
     while(start<end){

        temp=num[start];
        num[start]=num[end];
        num[end]=temp;
        start++;
        end--;

     }
   }
   public static  void sr(int num[] , int n)
   {
     int num2[]=new int[n];
     for(int i=0;i<n;i++)
     {
        num2[i]=num[n-1-i];
     }

     for(int j=0;j<num2.length;j++)
     { 
        System.out.print(num2[j]+ " ");
     }
   }

   public static void ss(int num[], int n)
   {
     int currsum=0;
     int maxsum=0;
     int start,end;
     int prefix[]=new int[n];
     prefix[0]=num[0];

     for(int i=1;i<prefix.length;i++)
     {
        prefix[i]=prefix[i-1]+num[i];
     }

     for(int i=0; i<num.length;i++)
     {
         start=i;
         for(int j=1;j<num.length;j++)
         {
            end=j;

            currsum= (start==0)?prefix[end]:prefix[end]-prefix[start-1];

            if(maxsum<currsum)
            {
                maxsum=currsum;
            }
         }
     }
     System.out.print(maxsum);
   }
    public static void bubble(int num[])
    {
        int i,j,temp;
        for(i=0;i<num.length-1;i++)
        {
            for(j=0;j<num.length-1-i;j++)
            {
               if(num[j]>num[j+1])
               {
                temp=num[j];
                num[j]=num[j+1];
                num[j+1]=temp;
               }
            }
        }
    }
    public static void c(int num[])
    {   int largest=0;
       for(int i=0;i<num.length;i++)
       {
        largest=Math.max(largest,num[i]);
       }
        int count[]=new int[largest+1];

        for(int i=0;i<num.length;i++)
        {
            count[num[i]]++;
        }
        int j=0;
        for(int i=0;i<count.length;i++)
        {   while(count[i]> 0)
           {

            num[j]=i;
            j++;
            count[i]--;          }
        }
         for(int i=0;i<num.length;i++)
        {
            System.out.print(num[i]+" ");
        }

    }
    public static void main(String args[])

    { 
       
      /*  System.out.print("enter key");
        Scanner sc=new Scanner(System.in);
        key=sc.nextInt();*/

      //   System.out.print(Binary_search(num,key));

     // SubArray(num);
      /*  reverse(num);
     for(int i=0;i<num.length;i++){
      System.out.print(num[i] + " ");*/
      // int num[]={7,1,5,3,6,4};
    //  Ereverse(num,num.length);
   /* reverse(num);
    for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }*/


     
     // SumSub(num);
    // System.out.print(water(num));
   // System.out.print(stock(num));
/*   int matrix[][]={{10,20,30,40},
                   {15,25,35,45},
                   {27,29,37,48},
                   {32,33,39,50
                   

                       };
                       int key=50;

     System.out.print(find(matrix,key));*/
    
     int key=32;
     int num[]={5,4,7,6,2};
    // ss(num,num.length);
    /* for(int i=0;i<num.length;i++)
     {
        System.out.print(num[i]+ " ");
     }*/
    

    // System.out.print(bs(num,key))
   //c(num);
     int i ;
    //  int j=0;
    //   int max = Integer.MIN_VALUE;
    //   for(i=0;i<num.length;i++)
    //   {
    //       if(num[i]>max)
    //       {
    //         max=num[i];
    //       }
    //   } 

    //   int count[]= new int[max+1];
    //   for(i=0;i<num.length;i++)
    //   {
    //     count[num[i]]++;
    //   }   
     
    //   for(i=0;i<count.length;i++)
    //   {  while(count[i]>0){
    //      num[j] = i;
    //      j++;
    //      count[i]--;
    //   }
    //   }

    //   for(i=0;i<num.length;i++)
    //   {
    //     System.out.print(num[i]);
    //   }
    // int min_pos;

    // for( i=0;i<num.length;i++)
    // {  min_pos=i;
    //     for(int j=i+1;j<num.length;j++)
    //     {
    //         if(num[min_pos]>num[j])
    //         {
    //             min_pos =j;
    //         }
    //     }
    //     int temp =num[min_pos];
    //         num[min_pos] = num[i];
    //         num[i]= temp;
    // }
    //     for(  i=0;i<num.length;i++)
    //     {
    //         System.out.print(num[i]);
    //     }
    

