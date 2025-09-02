//polymorphism 
 
//  method overloading
import java.util.Scanner;

class Moverload{
    static Scanner sc=new Scanner(System.in);
    int m1(char c)
    {
        System.out.print(c);
        return sc.nextInt();
        
    }
    String m1(boolean b)
    {
        System.out.print(b);
        return sc.next();
        }
        
        public static void main(String[] args)
        {
            Moverload obj=new Moverload();
            System.out.print(obj.m1(sc.next().charAt(0)));
            System.out.print(obj.m1(sc.nextBoolean()));
        }
}