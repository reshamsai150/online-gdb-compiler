import java.util.Scanner;
class A
{
       static Scanner sc=new Scanner(System.in);
       double m1(short s)
       {
         System.out.println(s);
         class Amount
         {
            int m6(String s)
            {
               System.out.print(s);
               return sc.nextInt();
            }
         }
         Amount a=new Amount(); 
         System.out.println(a.m6(sc.next()));
         return sc.nextDouble();
        }
        public static void main(String[] args)
        {
           A obj=new A();
           System.out.println(obj.m1(sc.nextShort()));
        }
}

/*
output:
C:\Users\Sahit\OneDrive\Pictures\Desktop\java cvcorp\inner classes\local inner class>java A
2
2
welcome
welcome
12
12
12.34
12.34
*/