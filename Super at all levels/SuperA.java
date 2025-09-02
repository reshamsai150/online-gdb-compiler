//create a java applicatio where we need to satisfy super at all levels 

import java.util.Scanner;
class A
{
   static Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    double m1(char c)
    {
        System.out.println(c);
        return sc.nextDouble();
    }
    A(int a)
    {
        System.out.println(a);
    }
}
class SuperA extends A
{
    int n=sc.nextInt();
    {
    System.out.println(n);
    System.out.println(super.n);
        
    }
 
     double m1(char c)
     {
         System.out.println(super.m1(sc.next().charAt(0)));
         System.out.println(c);
         return sc.nextDouble();
     }
     SuperA(char c)
     {
         super(sc.nextInt());
     }
     public static void main(String[] args)
     {
         SuperA obj=new SuperA(sc.next().charAt(0));
         obj.m1(sc.next().charAt(0));
         
     }
    
}
//output
// h
// 67
// 85
// 67
// 89
// 89
// 85
// c
// d
// d
// 89.9
// 89.9
// c
// 78.9
