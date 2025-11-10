public class spiral{
    public static void  spiral_patten(int matrix[][])
    {
        int start_row=0;
        int end_row=matrix.length-1;
        int start_col=0;
        int end_col=matrix[0].length-1;

        while(start_row<=end_row && start_col<=end_col)
        { //top
            for(int j=start_col;j<= end_col;j++)
            {   
                System.out.print(matrix[start_row][j] + " ");
            }
            //right
            for(int i=start_row+1;i<=end_row;i++)
            { 
                
              System.out.print(matrix[i][end_col] + " ");
            }
            //bottotm
            for(int j=end_col-1;j>=start_col;j--)
            { if(start_row==end_row)
            {
                break;
            }
                System.out.print(matrix[end_row][j] + " ");
            }
            //left
            for( int i=end_row-1;i>=start_row+1;i--)
            { if(start_col==end_col)
            {
                break;
            }
                 System.out.print(matrix[i][start_col] + " ");
            }

            start_row++;
            start_col++;
            end_col--;
            end_row--;

     }
    }

    public static void main(String args[])
    {
        int matrix[][]={{1,2,3,4},
                          {5,6,7,8},
                          {9,0,11,12}
        };
           spiral_patten(matrix);               
    }
}