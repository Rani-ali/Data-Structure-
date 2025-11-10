//two string are anagram if they have same letter but in different order
import java.util.Arrays;
public class angram{
    public static void  anagram_check(String str,String str2)
    {
        if(str.length()==str2.length())
        {  //to lowercase for easy
             str= str.toLowerCase();
            str= str2.toLowerCase();
            char[] charstr=str.toCharArray();
            char[] charstr2=str2.toCharArray();
            //sort
            Arrays.sort(charstr);
            Arrays.sort(charstr2);

            boolean result=Arrays.equals(charstr,charstr2);
            if(result)
            {
               System.out.println(str + " "+ "and"+" "+ str2 +"are"+"  "+" anagram");
            }
            else{
                System.out.println(str +" "+ "and"+ str2 +"are"+ " 
                
                
                
                 "+ "not"+ "anagram"); 
            } 
        }
        else{
            System.out.println("not");
        }
    }
    public static void main(String args[])
    {  String str="rani";
       String str2="nira";

      anagram_check(str,str2);
    }
    }
