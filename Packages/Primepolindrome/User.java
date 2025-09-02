// 2nd User.java
package test;
import java.util.*;
import numbers.primary.*;
import numbers.secondary.*;

public class User
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println("1. prime \n 2. Palindrome");
        int choice = sc.nextInt();
        if(choice == 1)
        {
            System.out.println(Prime.isPrime(n));
        }
        else if(choice == 2)
        {
            System.out.println(Palindrome.isPol(n));
        }
    }
}
/*C:\corejava 212\packages>javac -d . Prime.java

C:\corejava 212\packages>javac -d . Palindrome.java

C:\corejava 212\packages>javac -d . User.java

C:\corejava 212\packages>java Test.User
Enter a number
8
1. prime
 2. Palindrome
1
not a prime

C:\corejava 212\packages>java Test.User
Enter a number
35
1. prime
 2. Palindrome
1
not a prime

C:\corejava 212\packages>java Test.User
Enter a number
353
1. prime
 2. Palindrome
2
Palindrome

C:\corejava 212\packages>java Test.User
Enter a number
356
1. prime
 2. Palindrome
2
not a Palindrome

C:\corejava 212\packages>java Test.User
Enter a number
27
1. prime
 2. Palindrome
1
not a prime

C:\corejava 212\packages>java Test.User
Enter a number
7
1. prime
 2. Palindrome
1
number is prime*/