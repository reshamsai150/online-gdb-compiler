// 1 interfcae 1 undefined,defined method inner interface which contains 1 abstract method then provide functionality
// for them and invoke all the methods by dynamic inputs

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
class Test implements A,B{
   
    public int m1(char c)
        {
            System.out.print(c);
            return sc.nextInt();
        }
        public char m3(long l)
        {
            System.out.print(l);
            return sc.next().charAt(0);
        }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
         Test obj=new Test();
        System.out.print(obj.m1(sc.next().charAt(0)));
        System.out.print(obj.m3(sc.nextLong()));
        System.out.print(obj.m2(sc.nextBoolean()));
    
        
    }
}


// g
// g
// 23
// 23
// 89076
// 89076
// s
// s
// true
// true
// byee
// byee