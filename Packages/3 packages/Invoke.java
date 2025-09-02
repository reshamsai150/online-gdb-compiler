package test;
import java.util.Scanner;
public class Invoke
{
public static void main(String[] args)
 {
 Scanner sc=new Scanner(System.in);
 CC1 x=new CC1();
 System.out.print(x.m(sc.next().charAt(0)));
 System.out.print(x.m1(sc.nextDouble()));
//call ab methods using same cc1 obj
CC2 x1=new CC2();
System.out.print(x1.m5(sc.next().charAt(0)));
System.out.print(p1.p2.I2.m6(sc.nextFloat()));
//call m4 using obj x2
//call m5 using x obj p1.p2.I2.m5
CC3 x2=new CC3();
System.out.print(x2.m8(sc.nextDouble()));
System.out.print(x2.m9(sc.next().charAt(0)));
//call m7,m8 using x2 obj
p1.p2.C1 x3=new p1.p2.C1(sc.nextDouble());
System.out.print(x3.m7(sc.nextInt()));
  }
}

/*

E:\online gdb compiler\Packages\3 packages>javac -d . I1.java

E:\online gdb compiler\Packages\3 packages>javac -d . I2.java

E:\online gdb compiler\Packages\3 packages>javac -d .Ab.java
error: no source files

E:\online gdb compiler\Packages\3 packages>javac -d . I1.java

E:\online gdb compiler\Packages\3 packages>javac -d . I2.java

E:\online gdb compiler\Packages\3 packages>javac -d . Ab.java

E:\online gdb compiler\Packages\3 packages>javac -d . C1.java

E:\online gdb compiler\Packages\3 packages>javac -d . CC1.java

E:\online gdb compiler\Packages\3 packages>javac -d . CC2.java

E:\online gdb compiler\Packages\3 packages>javac -d . CC3.java

E:\online gdb compiler\Packages\3 packages>javac -d . Invoke.java */

/* E:\online gdb compiler\Packages\3 packages>java test.Invoke
h
h
12
12
34567
34567.0
hlo
hlo
h
h
5
5
44.6
44.6
hii
hii
567890.09
567890.09
12
12
r
r
sai
sai
1235.67
1235.67
3
3
23.45
23.45  */