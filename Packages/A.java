//1package it contains a class which has 1static & 1 Non static variable and non static method and  // 1 parameterized constructor then invoke all the properties by providing dynamic inputs 

package p1;
import java.util.*;
public class A
{
  static Scanner sc=new Scanner(System.in);
  public int a=sc.nextInt();
  public static String s=sc.next();
  	public double m1(char c)
	{
	 System.out.print(c);
   	 return sc.nextDouble();
	}
      public A(float f)
	{
	 System.out.print("constructor"+f);
	}
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
A obj=new A(sc.nextFloat());
System.out.print(obj.m1(sc.next().charAt(0)));


}
}

/* E:\online gdb compiler\Packages>javac -d . A.java

E:\online gdb compiler\Packages>java p1.A
hii
12.3
14
constructor12.3
g
g
567
567.0  */