// 1 interfcae 1 undefined,defined method inner interface which contains 1 abstract method then provide functionality
// for them and invoke all the methods by dynamic inputs


// Using anonymous class
import java.util.Scanner;
interface A{
    static Scanner sc=new Scanner(System.in);
    int m1(char c);
    default String m2(boolean b)
    {
        System.out.print(b);
        return sc.next();
    }
    
    interface B{
        char m3(long l);
        
    }
    
}
class Test{
   
       
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        A obj1=new A()
        {
           public int m1(char c)
           {
            System.out.print(c);
            return sc.nextInt();
           } 
           
        };
        System.out.print(obj1.m1(sc.next().charAt(0)));
        
        System.out.print(obj1.m2(sc.nextBoolean()));
        A.B obj2=new A.B()
        {
           public char m3(long l)
            {
            System.out.print(l);
            return sc.next().charAt(0);
            } 
        };
     System.out.print(obj2.m3(sc.nextLong()));
        
    }
}