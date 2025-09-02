/* create a java application where we may rise 3 different types of exceptions and handle any one of them */


import java.util.*;
class A{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(10/n);
        String x="hello";
        System.out.print(x.charAt(n));
        catch(InputMisMatchException e)
        {
            System.out.print(e);
        }
        catch(ArithmeticException e)
        {
            System.out.print(e);
        }
        catch(StringIndexOutOfBoundsException e)
        {
            System.out.print(e);
        }
        //use only exception block at last bcoz if used furst it handles all exception rises Logger.error;
        
    }
    
}