/**
 * TASK-3: OOP Concepts Revision
 * Topics: Class, Object, Constructor, Encapsulation, Inheritance,
 *         Polymorphism, Abstraction, Interface
 * Assignment: Employee and Manager classes using Inheritance
 */

// ── Interface ─────────────────────────────────────────────────────────────────
interface Payable {
    double calculateBonus();
    void displayPaySlip();
}

interface Promotable {
    void promote(String newDesignation);
}

// ── Abstract Class ────────────────────────────────────────────────────────────
abstract class Person {
    private String name;
    private int    age;

    public Person(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    // Abstract method (forced override)
    public abstract void displayRole();

    // Getters & Setters (Encapsulation)
    public String getName()       { return name; }
    public void   setName(String n){ this.name = n; }
    public int    getAge()        { return age; }
    public void   setAge(int a)   { this.age = a; }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }
}

// ── Employee Class (extends Person, implements Payable, Promotable) ───────────
class Employee extends Person implements Payable, Promotable {

    private int    employeeId;
    private String department;
    private String designation;
    private double salary;

    // Constructor
    public Employee(int employeeId, String name, int age,
                    String department, String designation, double salary) {
        super(name, age);           // calls Person constructor
        this.employeeId  = employeeId;
        this.department  = department;
        this.designation = designation;
        this.salary      = salary;
    }

    // Encapsulation – getters / setters
    public int    getEmployeeId()            { return employeeId; }
    public String getDepartment()            { return department; }
    public void   setDepartment(String d)    { this.department = d; }
    public String getDesignation()           { return designation; }
    public void   setDesignation(String des) { this.designation = des; }
    public double getSalary()                { return salary; }
    public void   setSalary(double s)        { this.salary = s; }

    // Abstract method implementation
    @Override
    public void displayRole() {
        System.out.println(getName() + " is an Employee in " + department);
    }

    // Payable interface
    @Override
    public double calculateBonus() {
        return salary * 0.10;   // 10% bonus
    }

    @Override
    public void displayPaySlip() {
        System.out.println("─── Pay Slip ───────────────────────────");
        System.out.println("ID          : " + employeeId);
        System.out.println(super.toString());
        System.out.println("Designation : " + designation);
        System.out.println("Department  : " + department);
        System.out.printf ("Salary      : ₹%.2f%n", salary);
        System.out.printf ("Bonus (10%%) : ₹%.2f%n", calculateBonus());
        System.out.printf ("Total       : ₹%.2f%n", salary + calculateBonus());
        System.out.println("────────────────────────────────────────");
    }

    // Promotable interface
    @Override
    public void promote(String newDesignation) {
        System.out.println(getName() + " promoted from " + designation
                           + " → " + newDesignation);
        this.designation = newDesignation;
        this.salary     *= 1.20;   // 20% salary hike on promotion
    }

    // Method Overriding (Polymorphism)
    @Override
    public String toString() {
        return "Employee[" + employeeId + "] " + super.toString()
               + ", Designation: " + designation
               + ", Salary: " + salary;
    }
}

// ── Manager Class (extends Employee – Inheritance) ────────────────────────────
class Manager extends Employee {

    private int    teamSize;
    private String projectName;

    // Constructor
    public Manager(int employeeId, String name, int age,
                   String department, double salary,
                   int teamSize, String projectName) {
        super(employeeId, name, age, department, "Manager", salary);
        this.teamSize    = teamSize;
        this.projectName = projectName;
    }

    public int    getTeamSize()          { return teamSize; }
    public String getProjectName()       { return projectName; }
    public void   setTeamSize(int t)     { this.teamSize = t; }
    public void   setProjectName(String p){ this.projectName = p; }

    // Override displayRole (Polymorphism)
    @Override
    public void displayRole() {
        System.out.println(getName() + " is a Manager leading project: " + projectName);
    }

    // Override calculateBonus – managers get 20%
    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }

    // Override displayPaySlip
    @Override
    public void displayPaySlip() {
        super.displayPaySlip();
        System.out.println("Team Size   : " + teamSize);
        System.out.println("Project     : " + projectName);
        System.out.println("────────────────────────────────────────");
    }

    @Override
    public String toString() {
        return "Manager[" + getEmployeeId() + "] " + getName()
               + ", Project: " + projectName
               + ", Team: " + teamSize;
    }
}

// ── Main ─────────────────────────────────────────────────────────────────────
public class OOPDemo {

    public static void main(String[] args) {

        System.out.println("========== OOP Concepts Demo ==========\n");

        // Creating Employee objects
        Employee emp1 = new Employee(101, "Alice Johnson", 28,
                                     "Development", "Junior Developer", 45000);
        Employee emp2 = new Employee(102, "Bob Smith", 32,
                                     "QA", "Test Engineer", 52000);

        // Creating Manager object
        Manager mgr1 = new Manager(201, "Carol White", 38,
                                   "Development", 90000, 5, "Inventory System");

        // Display roles (Polymorphism – method overriding)
        System.out.println("--- Roles ---");
        emp1.displayRole();
        emp2.displayRole();
        mgr1.displayRole();

        // Pay slips
        System.out.println("\n--- Pay Slips ---");
        emp1.displayPaySlip();
        emp2.displayPaySlip();

        System.out.println("\n--- Manager Pay Slip ---");
        mgr1.displayPaySlip();

        // Promote employee
        System.out.println("\n--- Promotion ---");
        emp1.promote("Senior Developer");
        System.out.println("Updated salary: ₹" + emp1.getSalary());

        // Polymorphism via parent reference
        System.out.println("\n--- Polymorphism via Parent Reference ---");
        Person[] people = {emp1, emp2, mgr1};
        for (Person p : people) {
            p.displayRole();    // each calls its OWN overridden version
        }

        // toString overrides
        System.out.println("\n--- toString ---");
        System.out.println(emp1);
        System.out.println(mgr1);
    }
}
