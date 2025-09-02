import java.util.Scanner;
class A{
     Scanner sc=new Scanner(System.in);
    private int b=sc.nextInt();
    String m1(char c)
    {
        System.out.print(c);
        return sc.next();
        
    }
    class B{
        double m2(int a)
        {
            
            System.out.print(a);
            System.out.print(b);
            return sc.nextInt();
        }
        
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        A obj=new A();
        // use outer class reference for inner object creation
        // A. used as class B is inner class of A so accessed like this 
        A.B obj1=obj.new B();
        System.out.print(obj.m1(sc.next().charAt(0)));
        System.out.print(obj1.m2(sc.nextInt()));
    }
    
}