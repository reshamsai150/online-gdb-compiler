// Encapsulation
// Create a java application where we have one class Insta , it contains a private field password then provide setter()
// and getter() methods for this variable and we have a class User,
// from here reset the password and disply new password to the user by providing dynamic inputs

import java.util.Scanner;
class Insta
{
    static Scanner sc=new Scanner(System.in);
    private String password=sc.next();
    void setter(String password)
    {
        this.password=password;
    }
    String getter()
    {
        return password;
    }
    
}
class User
{
    public static void main(String[] args)
    {
        Insta obj=new Insta();
        obj.setter(Insta.sc.next());
        System.out.print(obj.getter());
    }
}
