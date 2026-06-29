/**
 * TASK-10: Mock Interview Round
 * =========================================================
 * Complete answers with code examples for all interview questions.
 * =========================================================
 */
public class MockInterviewAnswers {

    /* ═══════════════════════════════════════════════════════════════════════
     * JAVA BASICS
     * ═══════════════════════════════════════════════════════════════════════
     *
     * Q1. What is Java?
     * ─────────────────
     * Java is a high-level, object-oriented, platform-independent programming
     * language developed by Sun Microsystems (now Oracle) in 1995.
     * Key features:
     *   • Object-Oriented      – everything is an object
     *   • Platform-Independent – "Write Once, Run Anywhere" via JVM
     *   • Strongly Typed       – data types checked at compile time
     *   • Automatic Memory Mgmt – Garbage Collector
     *   • Multithreaded        – built-in threading support
     *
     * Q2. What is JVM?
     * ─────────────────
     * JVM (Java Virtual Machine) is an abstract machine that:
     *   1. Loads bytecode (.class files)
     *   2. Verifies bytecode for security
     *   3. Interprets / JIT-compiles bytecode to machine code
     *   4. Manages memory (Heap, Stack, Method Area)
     *   5. Runs Garbage Collection
     * JVM makes Java platform-independent because it translates bytecode into
     * the native instruction set of the host OS/hardware.
     *
     * Q3. Difference between JDK, JRE and JVM?
     * ──────────────────────────────────────────
     *   JDK (Java Development Kit)
     *     = JRE + Development Tools (javac, javadoc, jar, debugger)
     *     Used by: Developers to write and compile Java programs
     *
     *   JRE (Java Runtime Environment)
     *     = JVM + Class Libraries (java.lang, java.util, etc.)
     *     Used by: End-users to run Java applications
     *
     *   JVM (Java Virtual Machine)
     *     = Core runtime engine that executes bytecode
     *
     *   JDK ⊃ JRE ⊃ JVM  (JDK contains everything)
     *
     * Q4. Why is Java platform independent?
     * ──────────────────────────────────────
     * Java source code (.java) is compiled by javac into bytecode (.class).
     * Bytecode is not machine-specific; it runs on any OS that has a JVM.
     * Each OS/platform has its own JVM implementation that translates bytecode
     * to native machine code at runtime → "Write Once, Run Anywhere".
     */

    /* ═══════════════════════════════════════════════════════════════════════
     * OOP
     * ═══════════════════════════════════════════════════════════════════════
     *
     * Q1. What is Encapsulation?
     * ──────────────────────────
     * Encapsulation = bundling data (fields) and methods that operate on that
     * data within a class, and restricting direct access using access modifiers.
     *   • Declare fields as private
     *   • Provide public getters/setters
     * Real-time: ATM machine exposes buttons (methods) but hides internal
     * cash mechanism (private fields).
     *
     * Q2. What is Inheritance?
     * ────────────────────────
     * Inheritance allows a child class to acquire properties and behaviors
     * of a parent class using the 'extends' keyword.
     * Types: Single, Multilevel, Hierarchical (Java doesn't support Multiple
     * inheritance with classes – use interfaces instead).
     * Real-time: Manager IS-A Employee → Manager extends Employee
     *
     * Q3. Difference between Abstract Class and Interface?
     * ─────────────────────────────────────────────────────
     *
     *  Feature              | Abstract Class          | Interface
     *  ─────────────────────┼─────────────────────────┼──────────────────────
     *  Keyword              | abstract class          | interface
     *  Methods              | abstract + concrete     | abstract (default/static allowed in Java 8+)
     *  Variables            | any type                | public static final only
     *  Constructor          | ✅ Yes                  | ❌ No
     *  Multiple Inheritance | ❌ No (single extends)  | ✅ Yes (implement many)
     *  Access Modifiers     | any                     | public only
     *  When to use          | "IS-A" with shared code | Capability contract (Flyable, Serializable)
     *
     * Q4. What is Polymorphism?
     * ─────────────────────────
     * Polymorphism = "many forms" – same method name behaves differently.
     *
     * Compile-time (Static) – Method Overloading:
     *   Same method name, different parameters, resolved at compile time.
     *
     * Runtime (Dynamic)     – Method Overriding:
     *   Child class overrides parent method, resolved at runtime via dynamic
     *   dispatch.
     * Real-time: speak() on Animal reference calls Dog's bark or Cat's meow.
     */

    /* ═══════════════════════════════════════════════════════════════════════
     * COLLECTIONS
     * ═══════════════════════════════════════════════════════════════════════
     *
     * Q1. Difference between List and Set?
     * ──────────────────────────────────────
     *  Feature        | List                     | Set
     *  ───────────────┼──────────────────────────┼──────────────────────────
     *  Duplicates     | ✅ Allowed               | ❌ Not Allowed
     *  Order          | Maintains insertion order | Unordered (TreeSet = sorted)
     *  Index access   | ✅ get(index)            | ❌ No index access
     *  Null values    | Multiple nulls allowed   | One null (HashSet)
     *  Implementations| ArrayList, LinkedList    | HashSet, LinkedHashSet, TreeSet
     *
     * Q2. Difference between HashMap and HashSet?
     * ─────────────────────────────────────────────
     *  Feature        | HashMap                   | HashSet
     *  ───────────────┼───────────────────────────┼──────────────────────────
     *  Stores         | Key-Value pairs            | Only values (unique)
     *  Duplicates     | Unique keys, dup values OK | No duplicate values
     *  Null           | 1 null key, many null vals | 1 null value
     *  Interface      | Map                        | Set
     *  Implementation | HashSet uses HashMap internally
     */

    /* ═══════════════════════════════════════════════════════════════════════
     * EXCEPTION HANDLING
     * ═══════════════════════════════════════════════════════════════════════
     *
     * Q1. Difference between throw and throws?
     * ──────────────────────────────────────────
     *  throw  – used inside a method body to explicitly throw an exception.
     *           throw new InvalidAgeException("Age too low");
     *
     *  throws – used in method signature to declare that the method MAY throw
     *           a checked exception; caller must handle it.
     *           public void validate(int age) throws InvalidAgeException { }
     *
     * Q2. What is custom exception?
     * ──────────────────────────────
     * A user-defined exception class that extends Exception (checked) or
     * RuntimeException (unchecked) to represent application-specific errors.
     * Example: InvalidAgeException extends Exception
     * Benefit: Meaningful error messages and type-specific catch blocks.
     */

    /* ═══════════════════════════════════════════════════════════════════════
     * JAVA 8
     * ═══════════════════════════════════════════════════════════════════════
     *
     * Q1. What is Lambda Expression?
     * ────────────────────────────────
     * A lambda is an anonymous function (no name, no class) that can be
     * passed as an argument or stored in a variable.
     * Syntax: (parameters) -> expression  OR  (parameters) -> { block; }
     * Example: Runnable r = () -> System.out.println("Hello!");
     * Requirement: target type must be a Functional Interface.
     *
     * Q2. What is Stream API?
     * ────────────────────────
     * Streams provide a declarative, functional way to process collections
     * of data (filter, map, reduce, collect) without explicit loops.
     * Key operations:
     *   Intermediate (lazy): filter(), map(), sorted(), distinct(), limit()
     *   Terminal    (eager): collect(), forEach(), count(), reduce(), findFirst()
     *
     * Q3. Difference between map() and filter()?
     * ───────────────────────────────────────────
     *  map()    – TRANSFORMS each element. Input type may differ from output.
     *             e.g. stream of Employees → stream of names (String)
     *             employees.stream().map(Employee::getName)
     *
     *  filter() – SELECTS elements that match a predicate (boolean condition).
     *             e.g. keep only employees with salary > 50000
     *             employees.stream().filter(e -> e.getSalary() > 50000)
     *
     *  map()    changes values; filter() removes unwanted elements.
     */

    // ── Code demonstrations ───────────────────────────────────────────────────

    // Encapsulation
    static class BankAccount {
        private double balance;   // private field
        public BankAccount(double b) { this.balance = b; }
        public double getBalance()   { return balance; }
        public void deposit(double a){ if (a > 0) balance += a; }
    }

    // Polymorphism – overloading
    static int add(int a, int b)          { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int a, int b, int c)   { return a + b + c; }

    // Polymorphism – overriding
    static abstract class Animal { abstract void speak(); }
    static class Dog extends Animal { @Override public void speak(){ System.out.println("Woof!"); } }
    static class Cat extends Animal { @Override public void speak(){ System.out.println("Meow!"); } }

    public static void main(String[] args) {
        System.out.println("===== Mock Interview Code Examples =====\n");

        // Encapsulation
        BankAccount acc = new BankAccount(1000);
        acc.deposit(500);
        System.out.println("Balance: " + acc.getBalance());

        // Overloading
        System.out.println("add(1,2)     = " + add(1, 2));
        System.out.println("add(1.5,2.5) = " + add(1.5, 2.5));
        System.out.println("add(1,2,3)   = " + add(1, 2, 3));

        // Overriding
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal a : animals) a.speak();

        System.out.println("\nAll mock interview answers are documented as comments above.");
        System.out.println("Refer to the comment blocks for detailed explanations.");
    }
}
