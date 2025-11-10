import java.util.*;
public class dublicate{
    public static boolean search(int arr[])
    {  boolean flag =false;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1; j<arr.length-1;j++){
                if(arr[i]==arr[j])
                {
                  flag=true;
                }
            }
        }
        return flag;
    }

    public static void main(String args[])
    {
        int arr[]={1,2,1,3};
       System.out.print(search(arr));
    }
}