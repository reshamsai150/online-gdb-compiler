// create a java application where we have class insta it contains to private variables like username 
// and password then provide setter and getter methods for this variables and we have a class User from 
// here reset the values and display new values by providing dynamic inputs

import java.util.Scanner;
class Insta2
{
    static Scanner sc=new Scanner(System.in);
    private  String username=sc.next();
    private  int password=sc.nextInt();
    void setusername(String username)
    {
        this.username=username;
        
        
    }
    void setpassword(int password)
    {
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
class User{
    public static void main(String[] args)
    {
        Insta2 obj=new Insta2();
         System.out.println("Enter username & password");
         obj.setusername(Insta2.sc.next());
         obj.setpassword(Insta2.sc.nextInt());
         System.out.println("New username"+obj.getusername());
         System.out.println("New password"+obj.getpassword());
    }
}

// sai
// 123
// Enter username & password
// pranu
// 143
// pranu
// 143