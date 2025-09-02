/*CAJA where we 2 interfaces 1 abstract & 1 defined method each & an abstract class having 1 abstract and 1 defined method then inherit all these into a concrete class at a time and provide functionality for them invoke all the properties under main of separate class test by providing dynamic inputs */

import java.util.Scanner;
interface A
{ static Scanner sc=new Scanner(System.in);
  char m1(int a);
  static int m2(Boolean b) 
   {
    System.out.print(b);
   return sc.nextInt();
   }

}
interface B extends A
{
  long m3(double d);
  default String m4(char c)
   {
    System.out.print(c);
     return A.sc.next();
   }
}
abstract class C 
{
   abstract long m5(String s);
   char m6(int d)
   {
    System.out.print(d);
    return A.sc.next().charAt(0);  
   }
}
class Test2 extends C implements B,A
{
 static Scanner sc=new Scanner(System.in);
      public char m1(int a)
	{
	System.out.print(a);
   	return sc.next().charAt(0);
	}
        public long m3(double d)
	{
   	 System.out.print(d);
  	 return sc.nextLong();
	}
	long m5(String s)	
	{
   	System.out.print(s);
	return sc.nextLong();
	}
public static void main(String[] args)
{
  Scanner sc=new Scanner(System.in);
  Test obj=new Test();
  System.out.print(obj.m1(sc.nextInt()));
  System.out.print(A.m2(sc.nextBoolean()));
  System.out.print(obj.m3(sc.nextDouble()));
  System.out.print(obj.m5(sc.next()));
  System.out.print(obj.m6(sc.nextInt()));
  System.out.print(obj.m4(sc.next().charAt(0)));
}

}