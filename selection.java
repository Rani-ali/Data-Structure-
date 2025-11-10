public class selection{
    public static void selection_Short(int num[])
    {
        int i,j,min_pos;
        for(i=0;i<num.length-1;i++)
        {
            min_pos=i;
            for(j=i+1;j<num.length;j++)
            {
                if(num[min_pos]>num[j])
                {
                    min_pos=j;
                }
            }
            int temp;
            temp=num[min_pos];
            num[min_pos]=num[i];
            num[i]=num[min_pos];
        }
    }

    public static void main(String args[])
    {
        int num[]={1,3,5,7,6};
        selection_Short(num);
        for( int i=0;i<num.length;i++)
        {
            System.out.print(num[i]+ " ");
        }

        
        
    }
}