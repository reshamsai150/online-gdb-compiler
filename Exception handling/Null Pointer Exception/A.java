import java.util.Scanner;
class A
{

   void m1()
   {
    System.out.print("m1");

    }
  public static void main(String[] args)
  {
   Scanner sc=new Scanner(System.in);
   A x=null;
   try
   {
     x.m1();
    }
     catch(NullPointerException e)
     {
     System.out.print(e);

     }      
}
}

/* E:\online gdb compiler\Exception handling\Null Pointer Exception>java A
java.lang.NullPointerException: Cannot invoke "A.m1()" because "<local2>" is null   */