import java.util.Scanner;

/**
 * TASK-1: Java Fundamentals Revision
 * Topics: Variables, Data Types, Operators, User Input, Type Casting
 */
public class JavaFundamentals {

    public static void main(String[] args) {

        // ─── 1. VARIABLES & DATA TYPES ───────────────────────────────────────
        // Primitive Data Types
        byte   age       = 25;
        short  year      = 2024;
        int    salary    = 50000;
        long   population = 1400000000L;
        float  pi        = 3.14f;
        double precise   = 3.141592653589793;
        char   grade     = 'A';
        boolean isActive = true;

        System.out.println("=== Variables & Data Types ===");
        System.out.println("byte   age       : " + age);
        System.out.println("short  year      : " + year);
        System.out.println("int    salary    : " + salary);
        System.out.println("long   population: " + population);
        System.out.println("float  pi        : " + pi);
        System.out.println("double precise   : " + precise);
        System.out.println("char   grade     : " + grade);
        System.out.println("boolean isActive : " + isActive);

        // Reference Type
        String name = "John Doe";
        System.out.println("String name      : " + name);

        // ─── 2. OPERATORS ────────────────────────────────────────────────────
        System.out.println("\n=== Operators ===");

        int a = 10, b = 3;

        // Arithmetic
        System.out.println("Arithmetic Operators:");
        System.out.println("  a + b  = " + (a + b));
        System.out.println("  a - b  = " + (a - b));
        System.out.println("  a * b  = " + (a * b));
        System.out.println("  a / b  = " + (a / b));
        System.out.println("  a % b  = " + (a % b));

        // Relational
        System.out.println("Relational Operators:");
        System.out.println("  a > b  = " + (a > b));
        System.out.println("  a < b  = " + (a < b));
        System.out.println("  a == b = " + (a == b));
        System.out.println("  a != b = " + (a != b));

        // Logical
        boolean x = true, y = false;
        System.out.println("Logical Operators:");
        System.out.println("  x && y = " + (x && y));
        System.out.println("  x || y = " + (x || y));
        System.out.println("  !x     = " + (!x));

        // Assignment & Compound
        int c = 5;
        c += 3;  System.out.println("c += 3 → c = " + c);
        c -= 2;  System.out.println("c -= 2 → c = " + c);
        c *= 4;  System.out.println("c *= 4 → c = " + c);
        c /= 2;  System.out.println("c /= 2 → c = " + c);
        c %= 3;  System.out.println("c %= 3 → c = " + c);

        // Increment / Decrement
        int d = 5;
        System.out.println("d++  = " + d++);  // post-increment (prints 5, then d=6)
        System.out.println("++d  = " + (++d)); // pre-increment  (d=7, prints 7)

        // Ternary
        int max = (a > b) ? a : b;
        System.out.println("Max of " + a + " and " + b + " = " + max);

        // ─── 3. USER INPUT ───────────────────────────────────────────────────
        System.out.println("\n=== User Input ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name   : ");
        String userName = sc.nextLine();

        System.out.print("Enter your age    : ");
        int userAge = sc.nextInt();

        System.out.print("Enter your salary : ");
        double userSalary = sc.nextDouble();

        System.out.println("\nHello, " + userName + "!");
        System.out.println("Age    : " + userAge);
        System.out.println("Salary : " + userSalary);

        // ─── 4. TYPE CASTING ─────────────────────────────────────────────────
        System.out.println("\n=== Type Casting ===");

        // Widening (implicit) — smaller → larger type
        int  intVal    = 100;
        long longVal   = intVal;            // int → long
        double dblVal  = longVal;           // long → double
        System.out.println("Widening: int → long → double: " + dblVal);

        // Narrowing (explicit) — larger → smaller type (possible data loss)
        double pi2    = 3.99;
        int    piInt  = (int) pi2;          // truncates decimal
        System.out.println("Narrowing: double 3.99 → int: " + piInt);

        // String ↔ int conversions
        String numStr  = "123";
        int    parsed  = Integer.parseInt(numStr);
        String back    = String.valueOf(parsed);
        System.out.println("String \"123\" → int: " + parsed);
        System.out.println("int 123 → String: \"" + back + "\"");

        // char ↔ int
        char ch    = 'A';
        int  ascii = ch;                    // implicit widening
        char back2 = (char)(ascii + 1);     // explicit narrowing
        System.out.println("char 'A' → int (ASCII): " + ascii);
        System.out.println("int 66 → char: " + back2);

        sc.close();
    }
}
