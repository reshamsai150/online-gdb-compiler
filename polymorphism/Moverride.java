//Method Override here run Moverride class 

import java.util.Scanner;
class A
{
    static Scanner sc=new Scanner(System.in);
    char m1(int a)
    {
        System.out.println(a);
        System.out.println("hii");
        return sc.next().charAt(0);
    }
    
}
class Moverride extends A{
    
    char m1(int a)
    {
        System.out.println(a);
        System.out.println("hello");
        return sc.next().charAt(0);
    }
    public static void main(String[] args)
    {
        Moverride obj=new Moverride();
        System.out.println(obj.m1(obj.sc.nextInt()));
        
    }
    
    
}