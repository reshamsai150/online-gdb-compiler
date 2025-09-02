package p1;
import java.util.Scanner;
public abstract class Ab
{
 public static Scanner sc=new Scanner(System.in);
 public abstract String m1(double c);
 public char m2(int d)
{
  System.out.print(d);
  return sc.next().charAt(0); 
}

}