//upcasting 

import java.util.Scanner;
abstract class A
{
 abstract int m1(String s);
abstract float m2(char c);

}
abstract class B extends A
{
abstract Boolean m3(double d);
abstract char m4(int a);
}
abstract class C extends B
{
 abstract String m5(float f);
abstract double m6(Boolean b);

}
class Upcast extends C
{
static Scanner sc=new Scanner(System.in);
int m1(String s){
System.out.print(s);
return sc.nextInt();

}
float m2(char c)
{
System.out.print(c);
return sc.nextFloat();
}
Boolean m3(double d)
{
System.out.print(d);
return sc.nextBoolean();
}
char m4(int a)
{
System.out.print(a);
return sc.next().charAt(0);
}
String m5(float f)
{
System.out.print(f);
return sc.next();
}
double m6(Boolean b)
{
System.out.print(b);
return sc.nextDouble();
}
 
 public static void main(String[] args)
{
 Scanner sc=new Scanner(System.in);
  A obj=new Upcast();
  System.out.print(obj.m1(sc.next()));
 System.out.print(obj.m2(sc.next().charAt(0)));
B obj1=new Upcast();
System.out.print(obj1.m3(sc.nextDouble()));
System.out.print(obj1.m4(sc.nextInt()));
C obj2=new Upcast();
System.out.print(obj2.m5(sc.nextFloat()));
System.out.print(obj2.m6(sc.nextBoolean()));

}
}



// hii
// hii
// 67
// 67
// g
// g
// 78.89
// 78.89
// 67845.98
// 67845.98
// true
// true
// 56
// 56
// n
// n
// 78.56
// 78.56
// hello
// hello
// false
// false
// 457.98
// 457.98