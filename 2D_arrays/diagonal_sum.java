public class diagonal_sum
{
    public static int sum(int matrix[][])
    {
        int i,j;
        int sum=0;
        for(i=0;i<matrix.length;i++)
        {
            for(j=0;j<matrix[0].length;j++)
            {
                if(i==j)                   //not optimize code
                {
                    sum+=matrix[i][j];
                }
                 else if(i+j==matrix.length-1)
                {
                    sum+=matrix[i][j];
                }
            }
        }
        return sum;
    }

    public static int sum2(int matrix[][])
    {
        int i;
        int sum=0;
        for(i=0;i<matrix.length;i++)
        {
           sum+=matrix[i][i];
         if(i!=matrix.length-1-i)
           
           sum+=matrix[i][matrix.length-i-1];
           

        }

        return sum;
    }


    public static void main(String args[])
    {
        int metrix[][]={{1,2,3},
                        {5,6,7},
                        {9,10,11}

                    

                      };

     System.out.print( sum2
     
     (metrix)); 

    }
}