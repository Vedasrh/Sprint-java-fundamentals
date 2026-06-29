import java.util.Scanner;

/**
 * TASK-2: Conditions & Loops Revision
 * Topics: if, if-else, nested if, switch, for, while, do-while
 * Practice: Even/Odd, Prime, Factorial, Fibonacci, Multiplication Table
 */
public class ConditionsAndLoops {

    // ── Even / Odd ────────────────────────────────────────────────────────────
    static void evenOdd(int n) {
        if (n % 2 == 0) {
            System.out.println(n + " is Even");
        } else {
            System.out.println(n + " is Odd");
        }
    }

    // ── Prime Number ──────────────────────────────────────────────────────────
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // ── Factorial ─────────────────────────────────────────────────────────────
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // ── Fibonacci ─────────────────────────────────────────────────────────────
    static void fibonacci(int count) {
        int a = 0, b = 1;
        System.out.print("Fibonacci (" + count + " terms): ");
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
    }

    // ── Multiplication Table ──────────────────────────────────────────────────
    static void multiplicationTable(int n) {
        System.out.println("Multiplication Table of " + n + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("  %2d x %2d = %3d%n", n, i, n * i);
        }
    }

    // ── Switch Demo ───────────────────────────────────────────────────────────
    static void dayName(int day) {
        switch (day) {
            case 1: System.out.println("Monday");    break;
            case 2: System.out.println("Tuesday");   break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday");  break;
            case 5: System.out.println("Friday");    break;
            case 6: System.out.println("Saturday");  break;
            case 7: System.out.println("Sunday");    break;
            default: System.out.println("Invalid day number");
        }
    }

    // ── Do-While Demo ─────────────────────────────────────────────────────────
    static void doWhileDemo() {
        System.out.print("do-while (1 to 5): ");
        int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 5);
        System.out.println();
    }

    // ── Nested If Demo (Grade) ────────────────────────────────────────────────
    static void gradeCalc(int marks) {
        String grade;
        if (marks >= 90) {
            grade = "A+";
        } else if (marks >= 80) {
            grade = "A";
        } else if (marks >= 70) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if (marks >= 50) {
            grade = "D";
        } else {
            grade = "F (Fail)";
        }
        System.out.println("Marks: " + marks + " → Grade: " + grade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Conditions & Loops =====\n");

        // Even / Odd
        System.out.println("--- Even / Odd ---");
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        evenOdd(num);

        // Prime
        System.out.println("\n--- Prime Number ---");
        System.out.print("Enter a number: ");
        int pNum = sc.nextInt();
        System.out.println(pNum + (isPrime(pNum) ? " is Prime" : " is NOT Prime"));

        // Factorial
        System.out.println("\n--- Factorial ---");
        System.out.print("Enter a number: ");
        int fNum = sc.nextInt();
        System.out.println(fNum + "! = " + factorial(fNum));

        // Fibonacci
        System.out.println("\n--- Fibonacci ---");
        System.out.print("How many terms? ");
        int terms = sc.nextInt();
        fibonacci(terms);

        // Multiplication Table
        System.out.println("\n--- Multiplication Table ---");
        System.out.print("Enter a number: ");
        int tNum = sc.nextInt();
        multiplicationTable(tNum);

        // Switch
        System.out.println("\n--- Switch: Day Name ---");
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        dayName(day);

        // Do-While
        System.out.println("\n--- do-while ---");
        doWhileDemo();

        // Nested If
        System.out.println("\n--- Nested If: Grade ---");
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        gradeCalc(marks);

        sc.close();
    }
}
