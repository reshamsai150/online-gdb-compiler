//12-08-25 --->5

package test;
import pa1.*;
import pa1.pa2.*;
import java.util.*;
public class Invoke 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		C obj = new  C();
		System.out.print(obj.m1(sc.next().charAt(0)));
		System.out.print(obj.m2(sc.nextInt()));
		System.out.print(obj.m3(sc.nextDouble()));
		B2 obj1 = new B2(sc.nextShort());
		System.out.print(obj1.m4(sc.nextBoolean()));
	}
}

	
