package oops;

class Member
{
    String name;
    int age;
    String phoneNo;
    String address;
    double salary;

    
    Member(String name, int age, String phoneNo, String address, double salary)
    {
        this.name = name;
        this.age = age;
        this.phoneNo = phoneNo;
        this.address = address;
        this.salary = salary;
    }

    
    void printDetails()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNo);
        System.out.println("Address: " + address);
        System.out.println("Salary: " + salary);
    }
}


class Employee extends Member
{
    String specialization;

    Employee(String name, int age, String phoneNo, String address, double salary, String specialization)
    {
        super(name, age, phoneNo, address, salary);
        this.specialization = specialization;
    }

    void displayEmployee()
    {
        printDetails();
        System.out.println("Specialization: " + specialization);
    }
}


class Manager extends Member
{
    String department;

    Manager(String name, int age, String phoneNo, String address, double salary, String department)
    {
        super(name, age, phoneNo, address, salary);
        this.department = department;
    }

    void displayManager()
    {
        printDetails();
        System.out.println("Department: " + department);
    }
}


public class program1 {
    public static void main(String[] args)
    {

        Employee e1 = new Employee("Anu", 25, "9876543210", "Kochi", 30000, "Testing");
        Manager m1 = new Manager("Rahul", 35, "9123456780", "Trivandrum", 60000, "HR");

        System.out.println("Employee Details:");
        e1.displayEmployee();

        System.out.println("\nManager Details:");
        m1.displayManager();
    }
}