public class bitwise_operator
{  public static void even(int num)
  {
    int bitmash=1;
    if((num & bitmash)==0)
    {
         System.out.print("even");
    }
    else{
        System.out.print("odd");
    }
  }
    public static int getbit(int n,int i)
    {
        int bitmash=i<<i;
        if((bitmash & n) !=0)
        {
            return 1;
        }
        else{
            return 0;
        }
    }
    public static int clearbit(int n,int i)
    {
      int   bitmash= n<<i;
        return bitmash&n;
    }
    
    public static int setbit(int n,int i){
       int  bitmash=1<<i;
       return bitmash |n;
        
    }
    public static int countbits(int n)
    {
        int count=0;
        while(n>0)
        {
            if((n&1)!=0)
            {
                count++;
            }
            n=n>>1;
        }
        return count;
    }
    public static int fastexpo(int a ,int n)
    {
      int ans=1;
      while(n>0)
      {
        if((n&1)!=0)
        {
          ans=ans*a;
          
        }
        a=a*a;
       n= n>>1;
      }
      return ans;
    }
    public static int  modulo(int x,int n,int m)
    {
      int result=1;
      while(n>0)
      {
        
        if((n&1)!=0)
        {
          result=(result*x)%m;
        }
        else{
          x=(x*x)%m;

        }
       n= n>>1;
      }
      return result;
    }
    public static void main(String args[])
    { int num=7;
    
    
      System.out.print(modulo(3,5,7));
        
      // System.out.print(6>>1);

    }
}