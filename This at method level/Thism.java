//this at method level

import java.util.Scanner;
class Thism
{
    static Scanner sc=new Scanner(System.in);
    int m1(float f)
    {
        System.out.println(f);
        return sc.nextInt();
    }
    char m1(int d)
    {
        System.out.print(d);
        System.out.print(this.m1(sc.nextFloat()));
        return sc.next().charAt(0);
    }
    public static void main(String[] args)
    {
        Thism obj=new Thism();
        obj.m1(sc.nextInt());
    }
}