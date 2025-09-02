// create a java application where we have one abstract class which contains 2 defined , 2 undefined 
// methods parameterized constructor then provide functionality for these properties in a concrete class 
// and invoke them by providing dynamic inputs 

import java.util.Scanner;
abstract class Air{
    static Scanner sc=new Scanner(System.in);
    abstract String m1(int a);
    abstract int m2(boolean b);
    float m3(char c)
    {
        System.out.print(c);
        return sc.nextFloat();
    }
    double m4(int b)
    {
        System.out.print(b);
        return sc.nextDouble();
        
    }
    
    Air(int a)
    {
        System.out.print(a);
        System.out.print("constructor of abstract class");
    }
    
}

class Abstract2 extends Air{
    Abstract2()
    {
        super(sc.nextInt());
    }
    String m1(int a)
    {
     System.out.print(a);
     
     return sc.next();
     
    }
    int m2(boolean b)
    {
      System.out.print(b);
      return sc.nextInt();
    }
    public static void main(String[] args)
   {
    Abstract2 obj=new Abstract2();
    System.out.print(obj.m1(sc.nextInt()));
    System.out.print(obj.m2(sc.nextBoolean()));
    System.out.print(obj.m3(sc.next().charAt(0)));
    System.out.print(obj.m4(sc.nextInt()));
   }    
    
}

// 12
// 12constructor of abstract class
// 45
// 45
// hii
// hii
// true
// true
// 78
// 78
// k
// k
// 89.667
// 89.667
// 89
// 89
// 678
// 678.0