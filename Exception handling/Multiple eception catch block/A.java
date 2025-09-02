import java.util.*;
class A{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        try{
            int n=sc.nextInt();
        System.out.print(10/n);
        String x="hello";
        System.out.print(x.charAt(n)); 
        }
       
        catch(InputMismatchException |ArithmeticException|StringIndexOutOfBoundsException e)
        {
            System.out.print(e);
        }
      
        //use only exception block at last bcoz if used furst it handles all exception rises
        
    }
    
}
// hii
// java.util.InputMismatchException

// 12
// 0java.lang.StringIndexOutOfBoundsException: Index 12 out of bounds for length 5

// 0
// java.lang.ArithmeticException: / by zero