//12-08-25-->4

package test;
import pa1.*;
import pa1.pa2.*;
import java.util.*;
public class C extends B implements I1
{
	static Scanner sc = new Scanner(System.in);
	public String m1(char a)
	{
		System.out.println(a);
		return sc.next();
	}
	public float m2(int a)
	{
		System.out.println(a);
		return sc.nextFloat();
	}
	public C()
	{
		super(sc.next());
	}
}
