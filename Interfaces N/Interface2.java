// create a java application where we one interface it contains 2 abstract 2 defined methods
// then provide functionality for this interface in a concrete class and invoke them by providing
// dynamic inputs 
import java.util.Scanner;
interface I1
{
    static Scanner sc=new Scanner(System.in);
    long m1(int a);
    float m2(boolean b);
    static String m3(char c)
    {
        System.out.print(c);
        return sc.next();
    }
    default int m4(long l)
    {
        System.out.print(l);
        return sc.nextInt();
    }
    
}
class Interface2 implements I1
{
 public long m1(int a)
 {
     System.out.print(a);
     return I1.sc.nextLong();
 }
 public float m2(boolean b)
 {
     System.out.print(b);
     return I1.sc.nextFloat();
 }
 public static void main(String[] args)
 {
     Scanner sc=new Scanner(System.in);
     I1 obj=new Interface2();
     System.out.print(I1.m3(sc.next().charAt(0)));
     System.out.print(obj.m1(sc.nextInt()));
     System.out.print(obj.m2(sc.nextBoolean()));
     System.out.print(obj.m4(sc.nextLong()));
     
 }
}

// y
// y
// hii
// hii
// 34
// 34
// 3456
// 3456
// true
// true
// 45.67
// 45.67
// 98655
// 98655
// 35
// 35