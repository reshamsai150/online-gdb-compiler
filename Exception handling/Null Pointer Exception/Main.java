import java.util.Scanner;
class Main
{
  public static void main(String[] args)
  {
   Scanner sc=new Scanner(System.in);
   String x=null;
   try
   {
     System.out.print(x.length());
   }
    catch(NullPointerException e)
    {
     System.out.print(e);
     System.out.print(e.getMessage());
     e.printStackTrace();

    } 
  } 


}


/* E:\online gdb compiler\Exception handling\Null Pointer Exception>java Main
java.lang.NullPointerException: Cannot invoke "String.length()" because "<local2>" is nullCannot invoke "String.length()" because "<local2>" is nulljava.lang.NullPointerException: Cannot invoke "String.length()" because "<local2>" is null
        at Main.main(Main.java:10)  */