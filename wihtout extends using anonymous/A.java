// 1 abstract class which contains 1 abstract method and a parametrised constructor then provide
// functionality for this class without using extends keyword 

import java.util.Scanner;
abstract class A{

    abstract int m1(char c);
    A(String s)
    {
     System.out.print(s);   
    }
 public static void main(String[] args)  
      {
          
   Scanner sc=new Scanner(System.in);
    A obj=new A(sc.next())
    {
    int m1(char c)
     {
         System.out.print(c);
         return sc.nextInt();
     }
    };
    System.out.print(obj.m1(sc.next().charAt(0)));
      }
}

// hii
// hii
// r
// r
// 12
// 12