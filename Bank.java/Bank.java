/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;
class Bank
{
static Scanner sc=new Scanner(System.in);
static double balance=sc.nextDouble();
double withdraw(double amount)
{
    balance=balance-amount;

    return balance;
}
double deposit(double amount)
{
    balance=balance+amount;
   
    return balance;
}
public static void main(String[] args)
{
  Bank obj=new Bank();
  String choice=sc.next();
  if(choice=="deposit")
  {
     System.out.println(obj.deposit(sc.nextDouble())); 
  }
  else{
      System.out.println(obj.withdraw(sc.nextDouble()));
  }
}
}