public class asignment{
    public static boolean anagram(String str,String str2)
    {
         boolean flag =true;
         for(int i=0;i<str.length();i++)
         { 
            for(int j=0;j<str2.length();j++)
           {
             if(str.charAt(i)==str2.charAt(j))
             {
                flag=true;
             }
             else{
             flag=false;
             }
             
            
         }}
         return flag;
      }
       public static String lowcount(String str)
       {
        StringBuilder vowel= new StringBuilder("");
        Integer count=0;
        for(int i=0;i<str.length();i++)
        {  char ch= str.charAt(i);
            if(ch=='a'||ch=='i'||ch=='o'||ch=='u'||ch=='e')
            {
              count++;
            }

        }
        vowel.append(count.toString());
        return vowel.toString();
       }
      public static void main(String args[])
       {  
       /* String str="nair";
        String str2="rani";
        System.out.print(anagram(str,str2));*/

        String s1=new String("rani");
        String s2=s1.intern();

       

        System.out.println(s1);
         System.out.println(s2);
         if(s1==s2)
         {
          System.out.println("true");
         }
         else{
          System.out.println("false");
         }
        if(s1.equals(s2))
        {
           System.out.println("true");
        }
      if(s1.intern()==s2.intern())
      {
         System.out.println("yes");
      }
      StringBuffer name=new StringBuffer("Rani");
      System.out.println (name.append("ali"));
      System.out.println(name.delete(1,3));
      System.out.println( name.charAt(2));
      System.out.println(name.replace(1,4,"java"));
      }
}