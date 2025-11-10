public class count_shorting{
    public static void counting(int num[])
    {
        int largest=Integer.MIN_VALUE;
        int i;
        for(i=0;i<num.length;i++)
        {
            largest=Math.max(largest,num[i]);
        }

        int count[]=new int[largest+1];
        //count frequency calculate krega
        for(i=0;i<num.length;i++)
        {
            count[num[i]]++;//zero bydefault rhete hain
        }

        //shorting
        int j=0;
        for(i=0;i<count.length; i++)
        {
            while(count[i]>0)
            {
                num[j]=i; //count array me na value 1 se range th arrage hoti hain ye value hai index nhi
                j++;
                count[i]--;
            
            }
        }


        public static void b(int num[])
        {
            int i,j;
            
        }
    }
        public static void main(String args[])
        {   int num[]={1,4,5,3,2,1,1,7,8};
            counting(num);
           // for( int i=0;i<num.length;i++)
            {
                System.out.print(num[i]+ " ");
            }

        }

    }
