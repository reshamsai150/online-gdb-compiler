// 1 abstract class which contains 1 defined and undefined method then inherit this class into
// another abstract classwhich contains one defined one undefined method then provide the functionality 
// for this class in concrete class we have a separate class which contains 1 static,1 non static
// method ansd a paramterised constructor then invoke all these properties under main of 
// separate class Test by providing dynamic inputs


import java.util.Scanner;
abstract class A
{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(float f);
    String m2(double d)
    {
        System.out.print(d);
        return sc.next();
    }
    
    
}
abstract class B extends A{
    abstract char m3(String s);

    boolean m4(int d)
    {
        System.out.print(d);
        return sc.nextBoolean();
    }
}

class C extends B{
    int m1(float f)
    {
        System.out.print(f);
        return sc.nextInt();
        
    }
    char m3(String s)
    {
        System.out.print(s);
        return sc.next().charAt(0);
    }
}
class Abstract3{
    
   
    static double m5(int s)
    {
        System.out.println("Static method"+s);
        return A.sc.nextDouble();
    }
    Boolean m6(float f)
    {
        System.out.println("non static method"+f);
        return A.sc.nextBoolean();
    }
    Abstract3()
    {
        
    }
   Abstract3char c)
    {
        System.out.print("constructor of class user"); 
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
       Abstract3 obj1=new Abstract3(sc.next().charAt(0));
       System.out.print(obj1.m6(sc.nextFloat()));
       System.out.print(obj1.m5(sc.nextInt()));
       C obj=new C();
       System.out.print(obj.m1(sc.nextFloat()));
        System.out.print(obj.m3(sc.next()));
     
         System.out.print(obj.m4(sc.nextInt()));
         
         System.out.print(obj.m2(sc.nextDouble()));
    }
}