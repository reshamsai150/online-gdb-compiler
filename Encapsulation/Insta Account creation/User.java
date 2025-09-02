// create a java application where we have class Insta it contains 3 private fields like username,
// password and mobile number then provide setter & getter methods for this variables 
// and we have class User which contains a non static method login invoke this method from main method 
// in login method ask user to enter the credentials,if both the credentails are correct then print 
// login successful or else if both the credentilas are incorrect then ask user whether he needs to know 
// his username if yes then ask to enter mobile number,if the given number matches with existing numberthen display 
// the username and redircet him to login based on his requirement,if mobile number mismatches then print user
// not found and ask him to renetr mobile number if he wants to do it or else print a user friendly 
// message,if only username is incorrect then ask user whether he need to reset the username if yes
// the reset the username and redirect him to login based on his requirment or else if only password is incorrect
// perform same operation as username by providing dynamic inputs 

import java.util.Scanner;

class Insta5 {
    private String username;
    private int password;
    private int mobileno;

    void setUsername(String username) {
        this.username = username;
    }

    void setPassword(int password) {
        this.password = password;
    }

    void setMobileNo(int mobileno) {
        this.mobileno = mobileno;
    }

    String getUsername() {
        return username;
    }

    int getPassword() {
        return password;
    }

    int getMobileno() {
        return mobileno;
    }
}

class User {
    static Scanner sc = new Scanner(System.in);
    Insta5 obj = new Insta5();

    User() {
        obj.setUsername("pranu");
        obj.setPassword(1234);
        obj.setMobileNo(9876);
    }

    void login() {
        System.out.println("Enter username and password:");
        String uname = sc.next();
        int pass = sc.nextInt();

        if (uname.equals(obj.getUsername()) && pass == obj.getPassword()) {
            System.out.println("Login Successful!");
        } else if (!uname.equals(obj.getUsername()) && pass != obj.getPassword()) {
            System.out.println("Both username and password are incorrect.");
            System.out.println("Do you want to know your username? (yes/no):");
            String choice = sc.next();

            if (choice.equals("yes")) {
                System.out.println("Enter your mobile number:");
                int mob = sc.nextInt();

                if (mob == obj.getMobileno()) {
                    System.out.println("Your username is: " + obj.getUsername());
                    login();
                } else {
                    System.out.println("User not found.");
                    System.out.print("Do you want to try entering the mobile number again? (yes/no): ");
                    String retry = sc.next();

                    if (retry.equals("yes")) {
                        System.out.println("Enter your mobile number:");
                        mob = sc.nextInt();

                        if (mob == obj.getMobileno()) {
                            System.out.println("Your username is: " + obj.getUsername());
                            login();
                        } else {
                            System.out.println("Still incorrect. Exiting for now.");
                        }
                    } else {
                        System.out.println("Okay! You can try again later.");
                    }
                }
            }
        } else if (!uname.equals(obj.getUsername()) && pass == obj.getPassword()) {
            System.out.println("Username is incorrect.");
            System.out.println("Do you want to reset your username? (yes/no):");
            String choice = sc.next();

            if (choice.equals("yes")) {
                System.out.println("Enter new username:");
                String newUsername = sc.next();
                obj.setUsername(newUsername);
                login();
            }
        } else if (uname.equals(obj.getUsername()) && pass != obj.getPassword()) {
            System.out.println("Password is incorrect.");
            System.out.println("Do you want to reset your password? (yes/no):");
            String choice = sc.next();

            if (choice.equals("yes")) {
                System.out.println("Enter new password:");
                int newPassword = sc.nextInt();
                obj.setPassword(newPassword);
                login();
            }
        }
    }

    public static void main(String[] args) {
        User obj2 = new User();
        obj2.login(); // call using the object
    }
}
