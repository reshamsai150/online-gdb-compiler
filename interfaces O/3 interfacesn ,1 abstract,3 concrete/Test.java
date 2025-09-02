interface A{
   int m1(char c);
   default String m2(double d)
    {
        System.out.print(d);
        return sc.next();
    }
}
interface B
{
    char m3(int d);
    
}
interface C{
    long m4(String s);
    boolean m5(int a)
    {
        
    }
}
abstract class D implements A,B,C
{
    abstract int m5(double d);
    float m6 (String s)
    {
        
    }
    D(int a)
    {
        
    }
}
class CC1 extends D
{
    public int m1(char c)
    {
       
       System.out.print(c); 
       return sc.nextInt();
    }
    public char m3(int d)
    {
        System.out.print(d);
        return sc.next().charAt(0);
    }
    public long m4(String s)
    {
        System.out.print(s);
        return sc.nextLong();
    }
    public int m5(double d)
    {
        System.out.print(d);
        return sc.nextInt();
    }
}
class CC2 extends D 
{
    
    
}
class CC3 extends D
{
    
    
}
class Test 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        
    }
}