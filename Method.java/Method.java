/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
//  Create a java application where we have 1 class  it contains 3 non 
// static methods and 3 static methods then invoke 3 non static under 3 
// static methods one each and static methods under main method by 
// providing dynamic inputs.
import java.util.Scanner;
class Method
{
    static Scanner sc=new Scanner(System.in);
    static Method obj=new Method();
    static void m1(float f)
    {
      System.out.print(f);
      obj.m4(sc.nextFloat());
    }
    static char m2(int b)
    {
       System.out.print(b);  
       obj.m5(sc.nextDouble());
       return sc.next().charAt(0);
    }
    static double  m3(int a)
    {
        System.out.print(a);
        
        obj.m6(sc.nextInt());
        return sc.nextDouble();
    }
    void m4(float f)
    {
        System.out.print(f);
    }
    void m5(double d)
    {
     System.out.print(d);   
    }
    void m6(int e)
    {
        System.out.print(e);
    }
    public static void main(String[] args)
    {
        m1(sc.nextFloat());
        System.out.print(m2(sc.nextInt()));
        System.out.print(m3(sc.nextInt()));
    }
    
}


