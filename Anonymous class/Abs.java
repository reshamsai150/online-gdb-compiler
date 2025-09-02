/* CAJA where we have one abstract class which contains one abstract method and a parameterized constructor then provide functionality for this class without using extends keyword */

import java.util.Scanner;
abstract class Abs
{
  
  abstract int m1(Boolean b);
  Abs(char a)
  {
    System.out.println(a);
  }
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
   Abs obj=new Abs(sc.next().charAt(0))
   {
     int m1(Boolean b)
     {
        System.out.println(b);
        return sc.nextInt();
     }
   }; 
    System.out.println(obj.m1(sc.nextBoolean()));
  }
}

/*
output:
C:\Users\Sahit\OneDrive\Pictures\Desktop\java cvcorp\inner classes\anonymous inner class>java Abs
@
@
true
true
78
78 */