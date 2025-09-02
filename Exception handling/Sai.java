/* CAJA  where we need to handle String index out of bounds exception */

import java.util.Scanner;
class Sai
{
  public static void main(String[] args)
  {
   Scanner sc=new Scanner(System.in);
   String s=sc.next();
   try
    {
      for(int i=0; ;i++)
      {
       System.out.print(s.charAt(i));
      }
    
    }
catch(StringIndexOutOfBoundsException e)
{
 System.out.println(e);
}
  }
}

/*E:\online gdb compiler\Exception handling>java Sai
sai
saijava.lang.StringIndexOutOfBoundsException: Index 3 out of bounds for length 3
E:\online gdb compiler\Exception handling>  */