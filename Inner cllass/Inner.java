// create a java application 1 class,non static method static inner class which contains 
// 1 static & non static method and invoke all these properties under main by providing 
// dynamic inputs

import java.util.Scanner;
class A{
     static Scanner sc=new Scanner(System.in); 
    boolean m1(int a)
    {
        System.out.print(a);
        return sc.nextBoolean();
    }
    static class Inner{
        static int m2(double d)
        {
          System.out.print(d);
          return sc.nextInt();
        }
        String m3(char c)
        {
            System.out.print(c);
            return sc.next();
        }
        public static void main(String[] args)
        {
           Scanner sc=new Scanner(System.in); 
           A obj=new A();
           System.out.print(obj.m1(sc.nextInt()));
           System.out.print(m2(sc.nextDouble()));
           //static inner class we can directly create Object
        // if outside class used then use A.
           Inner obj2=new Inner();
           System.out.print()
        }
    }
}