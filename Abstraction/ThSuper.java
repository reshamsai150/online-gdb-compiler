//this and super at all levels

import java.util.Scanner;
class A{
    static Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int m1(char c)
    {
        int a=sc.nextInt();
        System.out.print(this.a);
        System.out.print(c);
        return sc.nextInt();
    }
    double m1(boolean a)
    {
        System.out.println(this.m1(sc.next().charAt(0)));
        System.out.println(a);
        return sc.nextDouble();
    }
    A(float f)
    {
        System.out.println(f);
        
    }
    A(int c)
    {
     this(sc.nextFloat());
     System.out.println(c);
    }
}
class ThSuper extends A{
    int a=sc.nextInt();
    {
     System.out.println(a);
     System.out.println(super.a);
     
    }
    double m1(boolean a)
    {
        super.m1(sc.nextBoolean());
        System.out.println(a);
        return sc.nextDouble();
    }
    ThSuper(float f)
    {
        super(sc.nextInt());
    }
    public static void main(String[] args)
    {
        ThSuper obj=new ThSuper(sc.nextFloat());
        obj.m1(sc.nextBoolean());
    }
}