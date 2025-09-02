// is a ,has a,user a relationship

import java.util.Scanner;
class A{
    static Scanner sc=new Scanner(System.in);
    String m1(int a)
    {
        System.out.print(a);
        return sc.next();
    }
}
class B extends A{
 
    int m2(float f)
    {
     System.out.print(f);
     return sc.nextInt();
    }
    
    
}
//has a relationship
class User{
   B obj=new B();
    double  m3(char c)
    {
        System.out.print(c);
        return A.sc.nextDouble();
    }
}//user a relationship
class Relation{
    
String m4(float f)
 {
     System.out.print(f);
     return A.sc.next();
 }
   public static void main(String[] args)
    {
       
         User obj1=new User();
         Relation obj2=new Relation();
        System.out.print(obj2.m4(A.sc.nextFloat()));
        System.out.print(obj1.m3(A.sc.next().charAt(0)));
         System.out.print(obj1.obj.m2(A.sc.nextFloat()));
        System.out.print(obj1.obj.m1(A.sc.nextInt()));
    } 
}

// 45.67
// 45.67 
// hello
// hello 
// h
// h
// 67.89
// 67.89
// 45.23
// 45.23
// 56
// 56
// 89
// 89
// hiii!
// hiii!
