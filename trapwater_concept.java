import java.util.*;
public class trapwater_concept{
    public static int water()
    {
    int heigth[]={4,2,0,6,3,2,5};
    int n=heigth.length;
//caluclating maxleft boundary
int Maxleftb[]=new int[n];
 Maxleftb[0]=heigth[0];
 for(int i=1;i<n; i++)
 {
  Maxleftb[i]=  Math.max(heigth[i],Maxleft b[i-1]);
 }
 //calculating rightmax boundary
 int Maxrightb[]=new int[n];
 Maxrightb[n-1]= heigth[n-1];
 for(int i=n-2;i>=0;i--)
 {
    Maxrightb[i]=Math.max(heigth[i],Maxrightb[i+1]);
 }

 
int trapwater=0;
int waterlavel;
 for(int i=0;i<n;i++)
 {  waterlavel=Math.min(Maxleftb[i],Maxrightb[i]);
   trapwater+= waterlavel-heigth[i];

 }
return trapwater;
    }

 public static void main(String args[])
 {
    int ans;
    ans=water();
    System.out.print("trapwater"+ ans);
    
 }   
}
