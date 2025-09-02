//without using length()


import java.util.Scanner;
class Main
{
  public static void main(String[] args)
  {
   int i=0;
   Scanner sc=new Scanner(System.in);
   String s=sc.next();
   try
    {
      for(i=0; ;i++)
      {
      char c=s.charAt(i);
      }
    
    }
catch(StringIndexOutOfBoundsException e)
{
 System.out.println(e);
}
  }
}

/*
E:\online gdb compiler\Exception handling\length without length method>java Main
hello
java.lang.StringIndexOutOfBoundsException: Index 5 out of bounds for length 5  */
