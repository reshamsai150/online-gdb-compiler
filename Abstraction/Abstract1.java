// we have one abstrract class it contains 2 undefined methods then provide functionality for these 
// methods in a concrete class and invoke them by providing dynamic inputs 

import java.util.Scanner;
abstract class A{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(char c);
    abstract boolean m2(float f);
}
class Abstract extends A{
    
    int m1(char c)
    {
        System.out.println(c);
        System.out.println("method 1");
        return sc.nextInt();
    }
    boolean m2(float f)
    {
        System.out.println(f);
        System.out.println("method 2");
        return sc.nextBoolean();
        
    }
    public static void main(String[] args)
    {
        Abstract obj=new Abstract();
        System.out.print(obj.m1(sc.next().charAt(0)));
        System.out.print(obj.m2(sc.nextFloat()));
         
    }
    
}

// d
// d
// method 1
// 45
// 45
// 78.90
// 78.9
// method 2
// true
// true