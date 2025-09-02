// local variable and instance block which displays a user friendly msg and a variable then one static and 1 instance variable and parameterized 
// constructor then invoke all this properties by providing dynamic I/ps

import java.util.Scanner;
class Block{
    static Scanner sc=new Scanner(System.in);
   static double e=sc.nextDouble();
   boolean b=sc.nextBoolean();
   static{
       int a=sc.nextInt();
       System.out.print(a);
       System.out.print("its static block");
   }
   
   {
       double d=sc.nextDouble();
       System.out.print(d);
       System.out.print("Instance block"); 
   }
   static float f=sc.nextFloat();
   char c=sc.next().charAt(0);
   Block(String s)
   {
       System.out.print(s);
   }
   public static void main(String[] args)
   {
       Block obj=new Block(sc.next());
       System.out.print(f);
       System.out.print(obj.c);
       
   }
}

// 56.67
// 32
// 32its static block
// 78.89
// hii
// true
// 34.8
// 34.8Instance block