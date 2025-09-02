// create a java application where we have class insta it contains to private variables like username 
// and password then provide setter and getter methods for this variables and we have a class User from 
// here reset the values and display new values by providing dynamic inputs

import java.util.Scanner;
class Insta2
{
    static Scanner sc=new Scanner(System.in);
    private  String username=sc.next();
    private  int password=sc.nextInt();
    void setter(String username,int password)
    {
        this.username=username;
        this.password=password;
        
    }
    String getusername()
    {
      return username;  
    }
    int getpassword()
    {
      return password;  
    }
    
}
class username{
    public static void main(String[] args)
    {
        Insta2 obj=new Insta2();
        System.out.print("Enter username & password");
        obj.setter(Insta2.sc.next(),Insta2.sc.nextInt());
        System.out.println(obj.getusername());
         System.out.println(obj.getpassword());
    }
}

// sai
// 123
// Enter username & password
// pranu
// 143
// pranu
// 143