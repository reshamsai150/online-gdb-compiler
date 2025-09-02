import java.util.*;
interface I1
{
    Scanner sc=new Scanner(System.in);
    void setPass(String pass);
    static String m2(long a)
    {
        System.out.println(a);
        return sc.next();
    }
}
interface I2
{
    String getPass();
}
interface I3
{
    double m4(float a);
    default int m5(boolean a)
    {
        System.out.println(a);
        return I1.sc.nextInt();
    }
}
abstract class Ab implements I1,I2,I3
{
    abstract boolean m6(int a);
    float m7(double a)
    {
        System.out.println(a);
        return I1.sc.nextFloat();
    }
    Ab(short a)
    {
        System.out.println(a);
    }
}
class CC1 extends Ab
{
    CC1()
    {
        super(sc.nextShort());
        System.out.println("CC1");
    }
    public void setPass(String pass)
    {
        System.out.println(pass);
    }
    public String getPass()
    {
        System.out.println("getter");
        return sc.next();
    }
    public double m4(float a)
    {
        System.out.println(a);
        return sc.nextDouble();
    }
    boolean m6(int a)
    {
        System.out.println(a);
        return sc.nextBoolean();
    }
}
class CC2 extends Ab
{
    CC2()
    {
        super(sc.nextShort());
        System.out.println("CC2");
    }
    private String pass="hi";
    public void setPass(String pass)
    {
        this.pass=pass;
    }
    public String getPass()
    {
        System.out.println("getter");
        return pass;
    }
    public double m4(float a)
    {
        System.out.println(a);
        return sc.nextDouble();
    }
    boolean m6(int a)
    {
        System.out.println(a);
        return sc.nextBoolean();
    }
}
class CC3 extends Ab
{
    CC3()
    {
        super(sc.nextShort());
        System.out.println("CC3");
    }
    public void setPass(String pass)
    {
        System.out.println(pass);
    }
    public String getPass()
    {
        System.out.println("getter");
        return sc.next();
    }
    public double m4(float a)
    {
        System.out.println(a);
        return sc.nextDouble();
    }
    boolean m6(int a)
    {
        System.out.println(a);
        return sc.nextBoolean();
    }
}
public class Interfaces3
{
    static Scanner sc=I1.sc;
    static void invoke(Ab obj)
    {
        obj.setPass(sc.next());
        System.out.println(I1.m2(sc.nextLong()));
        System.out.println(obj.getPass());
        System.out.println(obj.m4(sc.nextFloat()));
        System.out.println(obj.m5(sc.nextBoolean()));
        System.out.println(obj.m6(sc.nextInt()));
        System.out.println(obj.m7(sc.nextDouble()));
    }
	public static void main(String[] args) {
		System.out.println("1 - CC1\n2 - CC2\n3 - CC3");
		int n=sc.nextInt();
		if(n==1)
		{
		    invoke(new CC1());
		}
		else if(n==2)
		{
		    invoke(new CC2());
		}
		else if(n==3)
		{
		   invoke(new CC3()); 
		}
	}
}