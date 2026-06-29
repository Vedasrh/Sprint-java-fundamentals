/**
 * TASK-5: Exception Handling Revision
 * Topics: try-catch, finally, throw, throws, Custom Exception
 * Assignment: InvalidAgeException for employee onboarding
 */

// ── Custom Exception ──────────────────────────────────────────────────────────
class InvalidAgeException extends Exception {

    private int age;

    public InvalidAgeException(String message) {
        super(message);
    }

    public InvalidAgeException(String message, int age) {
        super(message);
        this.age = age;
    }

    public int getAge() { return age; }
}

// ── Another custom exception ──────────────────────────────────────────────────
class InvalidSalaryException extends RuntimeException {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// ── Employee Onboarding Service ───────────────────────────────────────────────
class EmployeeOnboardingService {

    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 60;

    /**
     * Validates employee age before onboarding.
     * Uses 'throws' to declare checked exception.
     */
    public void validateAge(int age) throws InvalidAgeException {
        if (age < MIN_AGE) {
            throw new InvalidAgeException(
                "Employee age " + age + " is below minimum working age of " + MIN_AGE, age);
        }
        if (age > MAX_AGE) {
            throw new InvalidAgeException(
                "Employee age " + age + " exceeds maximum onboarding age of " + MAX_AGE, age);
        }
        System.out.println("Age " + age + " is valid. ✓");
    }

    /**
     * Validates salary (unchecked exception).
     */
    public void validateSalary(double salary) {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be positive. Got: " + salary);
        }
        System.out.println("Salary ₹" + salary + " is valid. ✓");
    }

    /**
     * Full onboarding with multiple exception scenarios.
     */
    public void onboardEmployee(String name, int age, double salary) {
        System.out.println("\nOnboarding: " + name);
        System.out.println("─".repeat(40));

        try {
            validateAge(age);
            validateSalary(salary);
            System.out.println("✅ " + name + " onboarded successfully!");

        } catch (InvalidAgeException e) {
            System.out.println("❌ Age Error  : " + e.getMessage());
            System.out.println("   Provided age: " + e.getAge());

        } catch (InvalidSalaryException e) {
            System.out.println("❌ Salary Error: " + e.getMessage());

        } catch (Exception e) {
            // Generic fallback
            System.out.println("❌ Unexpected error: " + e.getMessage());

        } finally {
            // Always executes – cleanup / audit log
            System.out.println("   [finally] Onboarding attempt logged for: " + name);
        }
    }
}

// ── Arithmetic & NullPointer demos ───────────────────────────────────────────
class ExceptionDemos {

    static void arithmeticDemo() {
        System.out.println("\n--- ArithmeticException (division by zero) ---");
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("[finally] block executed");
        }
    }

    static void nullPointerDemo() {
        System.out.println("\n--- NullPointerException ---");
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
    }

    static void arrayIndexDemo() {
        System.out.println("\n--- ArrayIndexOutOfBoundsException ---");
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    static void numberFormatDemo() {
        System.out.println("\n--- NumberFormatException ---");
        try {
        } catch (NumberFormatException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    static void multiCatchDemo() {
        System.out.println("\n--- Multi-catch ---");
        try {
            String[] data = {"10", "0", null, "abc"};
            for (String s : data) {
                int val = Integer.parseInt(s);   // may throw NumberFormatException
                System.out.println("100 / " + val + " = " + (100 / val));
            }
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Caught multi: " + e.getClass().getSimpleName()
                               + " – " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
    }
}

// ── Main ─────────────────────────────────────────────────────────────────────
public class ExceptionHandlingDemo {

    public static void main(String[] args) {

        System.out.println("========== Exception Handling Demo ==========\n");

        // Standard exception demos
        ExceptionDemos.arithmeticDemo();
        ExceptionDemos.nullPointerDemo();
        ExceptionDemos.arrayIndexDemo();
        ExceptionDemos.numberFormatDemo();
        ExceptionDemos.multiCatchDemo();

        // Custom exception – employee onboarding
        System.out.println("\n========== Employee Onboarding ==========");
        EmployeeOnboardingService service = new EmployeeOnboardingService();

        service.onboardEmployee("Alice Johnson", 28, 55000);   // ✅ valid
        service.onboardEmployee("Teen Intern",   15, 20000);   // ❌ too young
        service.onboardEmployee("Senior Hire",   65, 80000);   // ❌ too old
        service.onboardEmployee("Bob Smith",     30, -5000);   // ❌ bad salary
    }
}
