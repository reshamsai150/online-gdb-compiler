import java.util.Scanner;
class Methods{
    static Scanner sc=new Scanner(System.in);
    float m1(int a)
    {
        return sc.nextFloat();
        
    }
    int m1(double d)
    {
        this.m1(sc.nextInt());
        System.out.print("this is parent class method");
        return sc.nextInt();
    }

}
class Moverloadride extends Methods
{
    
    int m1(double d)
    {
        super.m1(sc.nextDouble());
        System.out.print("child class method");
        return sc.nextInt();
    }
     public static void main(String[] args)
     {
         Moverloadride obj=new Moverloadride();
    
         System.out.print(obj.m1(sc.nextDouble()));
         
     }
}