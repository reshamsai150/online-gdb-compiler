// create a java application where we class Insta which contains 2 private fields like username and 
// password then provide setter and getter methods for this varibles and we have a class User from here 
// if user wants to reset passowrd and display new password,if user want to reset username then reset 
// username and display new username,if user want to reset both then reset both by using constructor
// injection and display the updated values by providing dynamic inputs

import java.util.Scanner;
class Insta3
{
    static Scanner sc=new Scanner(System.in);
    private String username;
    private int password;
    
    // Default constructor
    Insta3() {}
    
    // Constructor for resetting both
    Insta3(String username, int password) {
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
class User{
    public static void main(String[] args)
    {
        Insta3 obj=new Insta3();
        System.out.println("Enter the choice 1/2/3");
        System.out.print("\n 1. reset setusername");
        System.out.print("\n 2.reset setpassword");
        System.out.print("\n 3.reset set username & password");
        int choice=Insta3.sc.nextInt();
        switch(choice){
            case 1:
                {
                  System.out.println("Enter new username: ");
                  obj.setusername(Insta3.sc.next());
                  System.out.println(obj.getusername());
                  
                  break; 
                }
            case 2:
                {
                  System.out.print("Enter new password: ");
                  obj.setpassword(Insta3.sc.nextInt());
                  System.out.println(obj.getpassword());
                  break;   
                }
            case 3:
                {
                  System.out.println("Enter new username & password: ");
                  obj.setusername(Insta3.sc.next());
                  obj.setpassword(Insta3.sc.nextInt());
                  System.out.println("New username & Password");
                  System.out.println(obj.getusername());
                  break;     
                }
                default:
                {
                    System.out.print("Invalid choice");
                }
        }
    }
}