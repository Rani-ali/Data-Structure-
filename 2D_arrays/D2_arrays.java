import java.util.*;
public class D2_arrays{
  
    public static boolean array(int matrix[][],int a)
    {
      for(int i=0;i<matrix.length;i++)
       {
        for(int j=0;j<matrix[0].length;j++)
        {
            if(matrix[i][j]==a)
            {
                System.out.println("Element found at (" + i + ", " + j + ")");
        }
        
       }


    }
     return true;
    }


    public static void main(String args[])
    {
       int matrix[][]=new int[3][4];
       int n=matrix.length;//row count
       int m=matrix[0].length;
       Scanner sc=new Scanner(System.in);
       for(int i=0;i<n;i++)
       {  for(int j=0;j<m;j++)
       {
        matrix[i][j]=sc.nextInt();
       }
       }

       for(int i=0;i<n;i++)
       {
        for(int j=0;j<m;j++)
        {
            System.out.print(matrix[i][j]+ " ");
        }
         System.out.println();
       }
       
     //  array(matrix,5);
  }
}
