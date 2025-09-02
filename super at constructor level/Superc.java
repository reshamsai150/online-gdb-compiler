//java program on 1 class instance variable parameterized constructor ,inherit to next class it also consists
//instance variable and parameterized constructor invoke them using parametrized constructor 
//super at constructor level
import java.util.Scanner;
class A{
    static Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    A(char c)
    {
        System.out.print(c);
    }
}
class Superc extends A{
    float f=sc.nextFloat();
    Superc(String s)
    {
        super(sc.next().charAt(0));
        System.out.print(s);
    }
    public static void main(String[] args)
    {
        Superc obj=new Superc(sc.next());
        System.out.println(obj.f);
        System.out.println(obj.a);
    }
}