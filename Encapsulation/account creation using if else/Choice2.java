// create a java application where we class Insta which contains 2 private fields like username and 
// password then provide setter and getter methods for this varibles and we have a class User from here 
// if user wants to reset passowrd and display new password,if user want to reset username then reset 
// username and display new username,if user want to reset both then reset both by using constructor
// injection and display the updated values by providing dynamic inputs

import java.util.Scanner;
class Insta4
{
    static Scanner sc=new Scanner(System.in);
    private String username;
    private int password;
    
    // Default constructor
    Insta4() {}
    
    // Constructor for resetting both
    Insta4(String username, int password) {
        this.username = username;
        this.password = password;
    }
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
class Choice2{
    public static void main(String[] args)
    {
        Insta4 obj=new Insta4();
        System.out.print("what you need to display");
        System.out.print("\n Username \n Password \n Both");
        String choice=Insta4.sc.next();
        if(choice.equals("Username"))
        {
                  System.out.println("Enter new username: ");
                  obj.setusername(Insta4.sc.next());
                  System.out.println(obj.getusername());
                  
        }
        else if(choice.equals("Password"))
        {
                  System.out.print("Enter new password: ");
                  obj.setpassword(Insta4.sc.nextInt());
                  System.out.println(obj.getpassword());
        }
        else if(choice.equals("Both")){
                 System.out.println("Enter new username & password: ");
                  obj.setusername(Insta4.sc.next());
                  obj.setpassword(Insta4.sc.nextInt());
                  System.out.println("New username");
                  System.out.println(obj.getusername());
                  System.out.println("New Password");
                  System.out.println(obj.getpassword());
        }
        else{
            System.out.print("Invalid choice");
        }
    }
    
}

// what you need to display
//  Username 
//  Password 
//  Both
// Both
// Enter new username & password: 
// pranu
// 200
   