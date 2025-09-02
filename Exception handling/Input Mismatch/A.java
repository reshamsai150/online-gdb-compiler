import java.util.*;
class A{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        while(true)
        {
            try{
                int n=sc.nextInt();
                 System.out.print(n);
                 break;
            }
            catch(InputMismatchException e)
            {
                System.out.print(e);
                sc=new Scanner(System.in);
            }
        }
    }
}

/*
hii
java.util.InputMismatchException
*/