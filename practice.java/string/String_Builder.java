public class String_Builder
{
   public static String compress(String str)
   {
     StringBuilder num= new StringBuilder("");
     for(int i=0;i<str.length();i++)
     {  Integer count=1;
        while(i<str.length()-1&& str.charAt(i)==str.charAt(i+1))
        {
          count++;
          i++;
        }
        num.append(str.charAt(i));
        if(count>1)
        {
          num.append(count.toString());
        }

     }
     return num.toString(




      
     );
   }
   public static void main(String args[]){
  /*  StringBuilder name=new StringBuilder("");
    for(int i=0;i<10;i++){
        name.append(i);
    }
    name.toString();
    System.out.print(name);
    System.out.print(name.getClass());*/

// string builder
/*
    StringBuilder str=new StringBuilder("");
     String name="rani ali a engineer";
    char ch=Character.toUpperCase(name.charAt(0));
    str.append(ch);
    for(int i=1;i<name.length(); i++)
    {
      if(name.charAt(i)==' ')
      {
        str.append(name.charAt(i));
        i++;
        str.append(Character.toUpperCase(name.charAt(i)));
      }
      else{
        str.append(name.charAt(i));
      }
    }
    str.toString();
    System.out.print(str);*/
    String str="aaabbccde";
    System.out.print(compress(str));



}
}