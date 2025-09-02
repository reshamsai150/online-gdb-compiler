import Test;
import java.util.*;
import p2.p3.*;
public class Invoke
{
   public static void main(String[] args)
{
   Scanner sc=new Scanner(System.in);
   CC obj=new CC(sc.next());
   System.out.print(obj.m1(sc.nextInt()));
   System.out.print(obj.m2(sc.nextDouble()));
   C obj2=new C(sc.nextBoolean());
  System.out.print(obj2.m4(sc.next().charAt(0)));
   B obj3=new B(sc.nextFloat());  
 
   
}


}
