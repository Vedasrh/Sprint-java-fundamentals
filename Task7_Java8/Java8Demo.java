import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * TASK-7: Java 8 Revision
 * Topics: Lambda Expressions, Functional Interface, Stream API
 * Assignment: Filter employees with salary > 50000
 */

// ─── Employee model used throughout this task ─────────────────────────────────
class Emp {
    private int    id;
    private String name;
    private String department;
    private double salary;

    public Emp(int id, String name, String department, double salary) {
        this.id         = id;
        this.name       = name;
        this.department = department;
        this.salary     = salary;
    }

    public int    getId()         { return id; }
    public String getName()       { return name; }
    public String getDepartment() { return department; }
    public double getSalary()     { return salary; }

    @Override
    public String toString() {
        return String.format("Emp{id=%-3d name=%-12s dept=%-12s salary=%.0f}",
                             id, name, department, salary);
    }
}

// ─── Custom Functional Interfaces ────────────────────────────────────────────
@FunctionalInterface
interface SalaryCalculator {
    double calculate(double base, double bonusPct);
}

@FunctionalInterface
interface EmpPredicate {
    boolean test(Emp emp);
}

// ─── Main Demo ───────────────────────────────────────────────────────────────
public class Java8Demo {

    static List<Emp> getSampleEmployees() {
        return Arrays.asList(
            new Emp(1,  "Alice",   "Engineering",  75000),
            new Emp(2,  "Bob",     "HR",           42000),
            new Emp(3,  "Carol",   "Engineering",  90000),
            new Emp(4,  "David",   "Marketing",    48000),
            new Emp(5,  "Eve",     "Engineering",  62000),
            new Emp(6,  "Frank",   "HR",           38000),
            new Emp(7,  "Grace",   "Marketing",    55000),
            new Emp(8,  "Henry",   "Engineering",  82000),
            new Emp(9,  "Iris",    "Finance",      69000),
            new Emp(10, "Jack",    "Finance",      45000)
        );
    }

    // ── 1. Lambda Expressions ─────────────────────────────────────────────────
    static void lambdaDemo() {
        System.out.println("===== Lambda Expressions =====");

        // Without Lambda (anonymous class)
        Runnable r1 = new Runnable() {
            @Override public void run() {
                System.out.println("Without lambda: Running!");
            }
        };
        r1.run();

        // With Lambda
        Runnable r2 = () -> System.out.println("With lambda   : Running!");
        r2.run();

        // Lambda with parameters
        Comparator<String> comp = (s1, s2) -> s1.compareTo(s2);
        List<String> names = new ArrayList<>(Arrays.asList("Carol", "Alice", "Bob"));
        names.sort(comp);
        System.out.println("Sorted names  : " + names);

        // Lambda with block body
        SalaryCalculator calc = (base, pct) -> {
            double bonus  = base * pct / 100;
            return base + bonus;
        };
        System.out.printf("Salary + 15%%  : %.2f%n", calc.calculate(50000, 15));

        System.out.println();
    }

    // ── 2. Functional Interfaces (built-in) ───────────────────────────────────
    static void functionalInterfaceDemo() {
        System.out.println("===== Functional Interfaces =====");

        // Predicate<T> – returns boolean
        Predicate<Integer> isAdult = age -> age >= 18;
        System.out.println("isAdult(20)   : " + isAdult.test(20));
        System.out.println("isAdult(15)   : " + isAdult.test(15));

        // Function<T,R> – transforms input
        Function<String, Integer> strLen = String::length;
        System.out.println("length('Hello'): " + strLen.apply("Hello"));

        // Consumer<T> – performs action, returns void
        Consumer<String> printer = s -> System.out.println("Consume: " + s);
        printer.accept("Hello Consumer!");

        // Supplier<T> – supplies a value
        Supplier<Double> random = Math::random;
        System.out.printf("Random value  : %.4f%n", random.get());

        // BiFunction<T,U,R>
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        System.out.println("5 * 6         : " + multiply.apply(5, 6));

        // UnaryOperator & BinaryOperator
        UnaryOperator<String> shout = s -> s.toUpperCase() + "!";
        System.out.println("Shout         : " + shout.apply("hello"));

        BinaryOperator<Integer> sum = Integer::sum;
        System.out.println("sum(3,7)      : " + sum.apply(3, 7));

        // Custom functional interface
        EmpPredicate highEarner = e -> e.getSalary() > 60000;
        Emp testEmp = new Emp(1, "Alice", "Eng", 75000);
        System.out.println("highEarner(Alice 75k): " + highEarner.test(testEmp));

        System.out.println();
    }

    // ── 3. Stream API ─────────────────────────────────────────────────────────
    static void streamDemo() {
        List<Emp> employees = getSampleEmployees();

        System.out.println("===== Stream API =====");

        // ── ASSIGNMENT: Filter employees with salary > 50000 ──────────────────
        System.out.println("--- Employees with Salary > 50,000 ---");
        employees.stream()
                 .filter(e -> e.getSalary() > 50000)
                 .forEach(System.out::println);

        // filter + map + collect
        System.out.println("\n--- Names of High-Earners (> 50k) ---");
        List<String> highEarnerNames = employees.stream()
            .filter(e -> e.getSalary() > 50000)
            .map(Emp::getName)
            .sorted()
            .collect(Collectors.toList());
        System.out.println(highEarnerNames);

        // sort by salary descending
        System.out.println("\n--- Sorted by Salary (Descending) ---");
        employees.stream()
                 .sorted(Comparator.comparingDouble(Emp::getSalary).reversed())
                 .forEach(e -> System.out.printf("  %-12s ₹%.0f%n",
                                                  e.getName(), e.getSalary()));

        // group by department
        System.out.println("\n--- Group by Department ---");
        Map<String, List<Emp>> byDept = employees.stream()
            .collect(Collectors.groupingBy(Emp::getDepartment));
        byDept.forEach((dept, emps) -> {
            System.out.println("  " + dept + ": "
                + emps.stream().map(Emp::getName).collect(Collectors.joining(", ")));
        });

        // average salary
        OptionalDouble avg = employees.stream()
            .mapToDouble(Emp::getSalary)
            .average();
        System.out.printf("%n--- Average Salary : ₹%.2f%n", avg.orElse(0));

        // max salary
        employees.stream()
                 .max(Comparator.comparingDouble(Emp::getSalary))
                 .ifPresent(e -> System.out.println("Highest Earner : " + e));

        // count Engineering employees
        long engCount = employees.stream()
            .filter(e -> "Engineering".equals(e.getDepartment()))
            .count();
        System.out.println("Engineering count: " + engCount);

        // sum of salaries
        double totalSalary = employees.stream()
            .mapToDouble(Emp::getSalary)
            .sum();
        System.out.printf("Total Salary   : ₹%.0f%n", totalSalary);

        // anyMatch / allMatch / noneMatch
        boolean anyAbove80k  = employees.stream().anyMatch(e -> e.getSalary() > 80000);
        boolean allAbove30k  = employees.stream().allMatch(e -> e.getSalary() > 30000);
        boolean noneBelow20k = employees.stream().noneMatch(e -> e.getSalary() < 20000);
        System.out.println("\nanyMatch salary > 80k  : " + anyAbove80k);
        System.out.println("allMatch salary > 30k  : " + allAbove30k);
        System.out.println("noneMatch salary < 20k : " + noneBelow20k);

        // Collectors.joining
        System.out.println("\n--- All Employee Names ---");
        String allNames = employees.stream()
            .map(Emp::getName)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println(allNames);

        // distinct, limit, skip (with simple integer stream)
        System.out.println("\n--- Integer Stream Ops ---");
        List<Integer> nums = Arrays.asList(5, 3, 8, 1, 3, 9, 5, 2, 8);
        System.out.println("Original  : " + nums);
        System.out.println("distinct  : "
            + nums.stream().distinct().collect(Collectors.toList()));
        System.out.println("sorted    : "
            + nums.stream().sorted().collect(Collectors.toList()));
        System.out.println("limit(4)  : "
            + nums.stream().sorted().limit(4).collect(Collectors.toList()));
        System.out.println("skip(3)   : "
            + nums.stream().sorted().skip(3).collect(Collectors.toList()));
        System.out.println("reduce(+) : "
            + nums.stream().reduce(0, Integer::sum));
    }

    public static void main(String[] args) {
        lambdaDemo();
        functionalInterfaceDemo();
        streamDemo();
    }
}
