import java.io.*;
import java.util.*;
import java.util.stream.*;

/**
 * TASK-11: Mini Project – Employee Management System
 * =====================================================
 * Demonstrates: OOP, Collections, Exception Handling,
 *               File Handling, Input Validation, Java 8 Streams
 */

// ── Custom Exceptions ─────────────────────────────────────────────────────────
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String msg) { super(msg); }
}
class DuplicateEmployeeException extends Exception {
    public DuplicateEmployeeException(String msg) { super(msg); }
}
class InvalidInputException extends RuntimeException {
    public InvalidInputException(String msg) { super(msg); }
}

// ── Abstract Base ─────────────────────────────────────────────────────────────
abstract class Person {
    private String name;
    private int    age;

    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() { return name; }
    public int    getAge()  { return age; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new InvalidInputException("Name cannot be empty");
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 18 || age > 65)
            throw new InvalidInputException("Age must be between 18 and 65. Got: " + age);
        this.age = age;
    }

    public abstract String getRole();
}

// ── Employee ──────────────────────────────────────────────────────────────────
class Employee extends Person {

    private static int  counter = 100;

    private int    id;
    private String email;
    private String department;
    private double salary;

    private static final String EMAIL_REGEX =
        "^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$";

    public Employee(String name, int age, String email,
                    String department, double salary) {
        super(name, age);
        this.id = ++counter;
        setEmail(email);
        setDepartment(department);
        setSalary(salary);
    }

    // For loading from file
    public Employee(int id, String name, int age, String email,
                    String department, double salary) {
        super(name, age);
        this.id = id;
        counter = Math.max(counter, id);
        setEmail(email);
        setDepartment(department);
        setSalary(salary);
    }

    public int    getId()           { return id; }
    public String getEmail()        { return email; }
    public String getDepartment()   { return department; }
    public double getSalary()       { return salary; }

    public void setEmail(String email) {
        if (!email.matches(EMAIL_REGEX))
            throw new InvalidInputException("Invalid email: " + email);
        this.email = email;
    }

    public void setDepartment(String dept) {
        if (dept == null || dept.trim().isEmpty())
            throw new InvalidInputException("Department cannot be empty");
        this.department = dept.trim();
    }

    public void setSalary(double salary) {
        if (salary <= 0)
            throw new InvalidInputException("Salary must be positive. Got: " + salary);
        this.salary = salary;
    }

    @Override
    public String getRole() { return "Employee"; }

    public String toCSV() {
        return id + "," + getName() + "," + getAge() + ","
               + email + "," + department + "," + salary;
    }

    public static Employee fromCSV(String line) {
        String[] p = line.split(",");
        return new Employee(Integer.parseInt(p[0].trim()),
                            p[1].trim(),
                            Integer.parseInt(p[2].trim()),
                            p[3].trim(), p[4].trim(),
                            Double.parseDouble(p[5].trim()));
    }

    @Override
    public String toString() {
        return String.format("ID:%-3d | %-12s | Age:%-3d | %-22s | %-12s | ₹%,.0f",
                             id, getName(), getAge(), email, department, salary);
    }
}

// ── Manager (Inheritance) ─────────────────────────────────────────────────────
class Manager extends Employee {

    private int    teamSize;
    private String projectName;

    public Manager(String name, int age, String email,
                   String department, double salary,
                   int teamSize, String projectName) {
        super(name, age, email, department, salary);
        this.teamSize    = teamSize;
        this.projectName = projectName;
    }

    @Override
    public String getRole() { return "Manager"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Team:%-2d | Project:%s",
                                                 teamSize, projectName);
    }
}

// ── Employee Repository (Collections + File Handling) ────────────────────────
class EmployeeRepository {

    private final Map<Integer, Employee> store = new LinkedHashMap<>();
    private final String filePath;

    public EmployeeRepository(String filePath) {
        this.filePath = filePath;
        loadFromFile();
    }

    // CRUD – Add
    public void add(Employee e) throws DuplicateEmployeeException {
        if (store.containsKey(e.getId()))
            throw new DuplicateEmployeeException("Employee with ID " + e.getId() + " already exists");
        store.put(e.getId(), e);
        saveToFile();
        System.out.println("✅ Added: " + e.getName() + " (ID=" + e.getId() + ")");
    }

    // CRUD – Read
    public Employee findById(int id) throws EmployeeNotFoundException {
        Employee e = store.get(id);
        if (e == null)
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
        return e;
    }

    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    // CRUD – Update
    public void updateSalary(int id, double newSalary) throws EmployeeNotFoundException {
        findById(id).setSalary(newSalary);
        saveToFile();
        System.out.println("✅ Salary updated for ID=" + id);
    }

    // CRUD – Delete
    public void delete(int id) throws EmployeeNotFoundException {
        findById(id);   // throws if not found
        store.remove(id);
        saveToFile();
        System.out.println("✅ Deleted employee ID=" + id);
    }

    // ── Stream Queries ────────────────────────────────────────────────────
    public List<Employee> filterBySalary(double minSalary) {
        return store.values().stream()
                .filter(e -> e.getSalary() > minSalary)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    public Map<String, List<Employee>> groupByDepartment() {
        return store.values().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    public OptionalDouble averageSalary() {
        return store.values().stream().mapToDouble(Employee::getSalary).average();
    }

    // ── File Handling ─────────────────────────────────────────────────────
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println("id,name,age,email,department,salary");
            store.values().forEach(e -> pw.println(e.toCSV()));
        } catch (IOException ex) {
            System.out.println("⚠️  Save error: " + ex.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(filePath);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (first) { first = false; continue; }
                Employee e = Employee.fromCSV(line);
                store.put(e.getId(), e);
            }
            if (!store.isEmpty())
                System.out.println("✅ Loaded " + store.size() + " records from file.");
        } catch (IOException ex) {
            System.out.println("⚠️  Load error: " + ex.getMessage());
        }
    }

    public int count() { return store.size(); }
}

// ── Main ─────────────────────────────────────────────────────────────────────
public class EmployeeManagementSystem {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Employee Management System  (Sprint 1) ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        EmployeeRepository repo = new EmployeeRepository("ems_data.csv");

        // ── Add employees ─────────────────────────────────────────────────
        System.out.println("─── Adding Employees ───");
        try {
            repo.add(new Employee("Alice Johnson", 28, "alice@company.com",
                                  "Engineering", 75000));
            repo.add(new Employee("Bob Smith",     32, "bob@company.com",
                                  "HR",           42000));
            repo.add(new Employee("Carol White",   30, "carol@company.com",
                                  "Finance",      68000));
            repo.add(new Employee("David Brown",   25, "david@company.com",
                                  "Marketing",    48000));
            repo.add(new Employee("Eve Davis",     35, "eve@company.com",
                                  "Engineering",  82000));
            repo.add(new Manager("Frank Wilson",   40, "frank@company.com",
                                 "Engineering",   95000, 5, "Inventory System"));
        } catch (DuplicateEmployeeException | InvalidInputException e) {
            System.out.println("❌ " + e.getMessage());
        }

        // ── Display all ───────────────────────────────────────────────────
        System.out.println("\n─── All Employees ───");
        repo.findAll().forEach(System.out::println);

        // ── Find by ID ────────────────────────────────────────────────────
        System.out.println("\n─── Find by ID ───");
        try {
            System.out.println(repo.findById(102));
            repo.findById(999);   // triggers exception
        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }

        // ── Update salary ─────────────────────────────────────────────────
        System.out.println("\n─── Update Salary ───");
        try {
            repo.updateSalary(101, 80000);
            System.out.println(repo.findById(101));
        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }

        // ── Delete ────────────────────────────────────────────────────────
        System.out.println("\n─── Delete Employee ───");
        try {
            repo.delete(104);
        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }

        // ── Stream Queries ────────────────────────────────────────────────
        System.out.println("\n─── Employees with Salary > 50,000 ───");
        repo.filterBySalary(50000).forEach(System.out::println);

        System.out.println("\n─── Group by Department ───");
        repo.groupByDepartment().forEach((dept, emps) -> {
            System.out.println("  " + dept + " (" + emps.size() + "):");
            emps.forEach(e -> System.out.println("    " + e.getName()
                             + " ₹" + (int)e.getSalary()));
        });

        repo.averageSalary().ifPresent(avg ->
            System.out.printf("%n─── Average Salary : ₹%.0f%n", avg));

        // ── Validation demo ───────────────────────────────────────────────
        System.out.println("\n─── Input Validation Demo ───");
        try {
            new Employee("", 25, "a@b.com", "HR", 30000);
        } catch (InvalidInputException e) {
            System.out.println("❌ Caught: " + e.getMessage());
        }
        try {
            new Employee("Young", 15, "y@b.com", "HR", 30000);
        } catch (InvalidInputException e) {
            System.out.println("❌ Caught: " + e.getMessage());
        }
        try {
            new Employee("NoEmail", 25, "not-an-email", "HR", 30000);
        } catch (InvalidInputException e) {
            System.out.println("❌ Caught: " + e.getMessage());
        }

        System.out.println("\n✅ Sprint 1 Mini Project completed.");
        new File("ems_data.csv").delete();
    }
}
