// Create a java application where we have one interface it contains two undefined methods
// then provide functionality for this in a concrete class and invoke them by 
// providing dynamic inputs.

import java.util.Scanner;
interface A{
    int m1(char c);
    double m2(boolean b);
    
}
class Interface implements A{
    static Scanner sc=new Scanner(System.in);
   public int m1(char c)
    {
        System.out.print(c);
        return sc.nextInt();
    }
    public double m2(boolean b)
    {
        System.out.print(b);
        return sc.nextDouble();
    }
    
    public static void main(String[] args)
    {
        A obj=new Interface();
        System.out.print(obj.m1(sc.next().charAt(0)));
        System.out.print(obj.m2(sc.nextBoolean()));
        
    }
}


// g
// g  
// 12
// 12
// true
// true
// 45678
// 45678.0