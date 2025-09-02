import java.util.Scanner;

class Employee2 {
    int emp_id;
    String emp_name;
    double emp_salary;

    void enterId(int id) {
        emp_id = id;
    }

    void enterName(String name) {
        emp_name = name;
    }

    void enterSalary(double salary) {
        emp_salary = salary;
    }

    void display() {
        System.out.println("ID: " + emp_id);
        System.out.println("Name: " + emp_name);
        System.out.println("Salary: " + emp_salary);
        System.out.println("------------------------");
    }
}
 class Employee{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee 1
        Employee emp1 = new Employee();
        System.out.println("Enter details for Employee 1:");
        System.out.print("Enter ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary1 = sc.nextDouble();

        emp1.enterId(id1);
        emp1.enterName(name1);
        emp1.enterSalary(salary1);

        // Employee 2
        Employee emp2 = new Employee();
        System.out.println("\nEnter details for Employee 2:");
        System.out.print("Enter ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name2 = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary2 = sc.nextDouble();

        emp2.enterId(id2);
        emp2.enterName(name2);
        emp2.enterSalary(salary2);

        // Employee 3
        Employee emp3 = new Employee();
        System.out.println("\nEnter details for Employee 3:");
        System.out.print("Enter ID: ");
        int id3 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name3 = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary3 = sc.nextDouble();

        emp3.enterId(id3);
        emp3.enterName(name3);
        emp3.enterSalary(salary3);

        System.out.println("\nEmployees with salary > 30000:");
        if (emp1.emp_salary > 30000) {
            emp1.display();
        }
        if (emp2.emp_salary > 30000) {
            emp2.display();
        }
        if (emp3.emp_salary > 30000) {
            emp3.display();
        }

       
    }
}
