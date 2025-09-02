/*it contains 1 static method,m1 having 2 integer parameters then perform the division operation on this parameter and invoke this method under method by using dynamic inputs if any exception occurs handle it */

import java.util.Scanner;
public class A
{
  	static void m1(int a,int b)
	{
	try
	{
 	 int c=a/b;
	}
	catch(ArithmeticException e)
	{
	 System.out.print(e);
	}
 	finally
	{
	System.out.print("This is an Arithmetic Exception");
	}
	}
public static void main(String[] args)
{
 Scanner sc=new Scanner(System.in);
m1(sc.nextInt(),sc.nextInt());
 

}
	
}

E:\online gdb compiler\Exception handling>java A
5
0
java.lang.ArithmeticException: / by zero