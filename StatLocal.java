import java.util.Scanner;
class A{
    static Scanner sc=new Scanner(System.in);
    static String m1(char a)
    {
        System.out.print(a);
        return sc.next();
    }
    A(String a)
    {
        System.out.print(a);
    }
    static class B
    {
        static int m3(boolean b)
        {
         System.out.print(b);
         return A.sc.nextInt();
        }
        long m4(int b)
        {
         System.out.print(b);
         return A.sc.nextLong();
        }
        class C 
        {
            short m5(String s)
            {
                System.out.print(s);
                return A.sc.nextShort();
            }
            
        }
        
       
    }
     boolean m6(short s)
        {
           
           class D{
               Float m7(char c)
               {
                   System.out.print(c);
                   return A.sc.nextFloat();
               }
              
           } D obj3=new D();
               System.out.print(obj3.m7(sc.next().charAt(0)));
            return A.sc.nextBoolean();
        }
}
class StatLocal
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        A obj=new A(sc.next());
        A.B obj1=new A.B();
        System.out.print(A.m1(sc.next().charAt(0)));
        System.out.print(A.B.m3(sc.nextBoolean()));
        System.out.print(obj1.m4(sc.nextInt()));
        A.B.C obj2=obj1.new C();
        System.out.print(obj2.m5(sc.next()));
        System.out.print(obj.m6(sc.nextShort()));
        
        
    }
}


// hello
// hello
// h
// h
// hii
// hii
// true
// true
// 12
// 12
// 45
// 45
// 6789
// 6789
// hii
// hii
// 54
// 54
// 56
// j
// j
// 67.89
// 67.89
// true
// true