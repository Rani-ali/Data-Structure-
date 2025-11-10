 import java.util.*;
public class insertion_short{
    public static void insertion(int num[])
    {
        int curr;
        int prev;
        for(int i=0;i<num.length;i++)
        {
            curr=num[i];
            prev=i-1;
           // find position
            while(prev>=0 && num[prev]>curr)
            {
                num[prev+1]=num[prev];//short elemnet se right me sift kra
                prev--;//ab piche bhi dekho
            }

            //insert
            num[prev+1]=curr;
        }
    }

        public static void main(String args[])
         {
        //     int num[]={1,5,6,7,2};
        //     insertion(num);
        //     for( int i=0;i<num.length;i++)
        // {
        //     System.out.print(num[i]+ " ");
        // }
         
        // Scanner sc=new Scanner(System.in);
        // int matrix [][] = new int [3][3];
        // int length =matrix[0].length;
        // for(int i =0; i<matrix.length;i++)
        // {  for(int j =0;j<length;j++)
        // {
        //     matrix[i][j] = sc.nextInt();
        // }
        // }
        // for(int i=0;i<3;i++)
        // {
        //     for(int j =0; j<3;j++)
        //     {
        //         System.out.print(matrix[i][j] + " ");
        //     }
        //     System.out.println();
        // }
           int matrix[][] ={{1,2,3};
           {4,5,6};
          {7,8,9};};
          


        }
    }
