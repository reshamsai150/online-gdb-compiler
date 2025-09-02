//this at constructor level
import java.util.Scanner;
class Thisc
{
    static Scanner sc=new Scanner(System.in);
    Thisc(int a)
    {
        System.out.println(a);
    }
    Thisc(float b)
    {
        this(sc.nextInt());
        System.out.println(b);
        
    }
    public static void main(String[] args)
    {
        Thisc obj=new Thisc(sc.nextFloat());
        
    }
}
