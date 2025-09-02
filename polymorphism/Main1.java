// both classes can have main method it can be called 

import java.util.Scanner;
class Air{
    static Scanner sc=new Scanner(System.in);
    static int a=sc.nextInt();
    public static void main(String[] args)
    {
        System.out.print(a);
    }
    
}
class Main1 extends Air{
    static char c=sc.next().charAt(0);
    public static void main(String[] args)
    {
        System.out.print(c);
        Main1.main(args);
    }
    
}