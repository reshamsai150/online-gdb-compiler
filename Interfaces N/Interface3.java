// create a java application where we have 1 interface,it contains 1 abstarct method inherit 
// this interface into another interface which contains 1 abstarct & 2 defined methods then inherit
// this interface in to an abstract class which contains 1 abstract method and a parameterised 
// constructor then provide functionality for this
// in a concrete class and invoke them by providing dynamic iputs

import java.util.Scanner;
interface A
{
    int m1(char c);
    
}
interface B extends A
{
    static Scanner sc=new Scanner(System.in);
    long m2(String s);
    static double m3(float f)
    {
        System.out.print(f);
        return sc.nextDouble();
    }
     default float m4(boolean b)
    {
        System.out.print(b);
        return sc.nextFloat();
    }
}
abstract class C implements B
{
    abstract double m5(int d);
    C(String s)
    {
        System.out.print(s);
    }
C()
{
System.out.print("default constructor");
}
}
class Interface3 extends C{
    static Scanner sc=new Scanner(System.in);
    public int m1(char c)
    {
      System.out.print(c);
      return sc.nextInt();
    }
    public  long m2(String s)
    {
        System.out.print(s);
        return sc.nextLong();
    }
    double m5(int d)
    {
        System.out.print(d);
        return sc.nextDouble();
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
      Interface3 obj=new Interface3();
      
       System.out.print(obj.m1(sc.next().charAt(0)));
       System.out.print(obj.m2(sc.next()));
       System.out.print(obj.m5(sc.nextInt()));
       
       System.out.print(B.m3(sc.nextFloat()));
       System.out.print(obj.m4(sc.nextBoolean()));
       
      
    }
    
    
    
}