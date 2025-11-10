public class freq{
    public static int search(int matrix[][])
    {   int count=0;
        for(int i=0;i<matrix.length;i++)
        {
            for( int j=0;j<matrix[0].length;j++)
            {
                if(matrix[i][j]==7)
                {
                    count++;
                }
            }
        }
        return count;
    }
    public static int  sum2(int matrix[][])
    {
        int sum=0;
        for(int j=0;j<matrix[0].length;j++)
        {
            sum+=matrix[1][j];
        }
        return sum;
    }
    public static void  transpose(int matrix[][])
    {
        for(int i=0;i<matrix[0].length;i++)
        {
            for(int j=0;j<matrix.length;j++)
            {
              System.out.print(matrix[j][i]+ " ");  
            }
            
        System.out.println();
        }
    }

    public static void main(String args[])
    {
        int matrix[][]={
            {1,4,9},
            {11,4,3}
            

        };
       transpose(matrix);
    }
}