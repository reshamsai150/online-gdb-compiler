import java.util.Scanner;
class Bank
{
    static Scanner sc=new Scanner(System.in);
    private String uname;
    private int pin;
    void setuname(String uname)
    {
        this.uname=uname;
    }
    void setpin(int pin)
    {
        this.pin=pin;
    }
    String getuname()
    {
        return uname;
    }
    int getpin()
    {
        return pin;
    }
    Bank(String uname,int pin)
    {
        this.uname=uname;
        this.pin=pin;
    }
    Bank()
    {
        
    }
    
}
class User 
{
    Bank obj=new Bank();
    void login()
    {
        obj.setuname("pranu");
        obj.setpin(1234);
        System.out.print("enter uname and pin");
        String name=Bank.sc.next();
        int pin=Bank.sc.nextInt(); 
        if(name.equals(obj.getuname()) && pin==obj.getpin())
        {
            System.out.print("Login successful");
        }
        else{
            System.out.print("Invalid credentials");
        }
    }
    public static void main(String[] args)
    {
        User obj2=new User();
        obj2.login();
    }
}