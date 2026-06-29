import java.util.*;

/**
 * TASK-9: Mock Coding Assessment
 * Program 1: Second largest number in array
 * Program 2: Palindrome string check
 * Program 3: Count vowels in string
 * Program 4: Reverse a number
 * Program 5: Find duplicate elements from a list
 * Program 6: Sort employees by salary
 */
public class MockAssessment {

    // ─── Helper: Employee ────────────────────────────────────────────────────
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name   = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return String.format("%-10s ₹%.0f", name, salary);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 1: Second Largest Number
    // ═══════════════════════════════════════════════════════════════════════
    static int secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }

        int first  = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first  = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            throw new RuntimeException("No second distinct largest element");
        }
        return second;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 2: Palindrome String
    // ═══════════════════════════════════════════════════════════════════════
    static boolean isPalindrome(String s) {
        if (s == null) return false;
        // Normalize: lowercase, remove non-alphanumeric
        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0, right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 3: Count Vowels
    // ═══════════════════════════════════════════════════════════════════════
    static int countVowels(String s) {
        if (s == null) return 0;
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) count++;
        }
        return count;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 4: Reverse a Number
    // ═══════════════════════════════════════════════════════════════════════
    static long reverseNumber(long num) {
        boolean negative = num < 0;
        num = Math.abs(num);

        long reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }
        return negative ? -reversed : reversed;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 5: Find Duplicate Elements
    // ═══════════════════════════════════════════════════════════════════════
    static <T> List<T> findDuplicates(List<T> list) {
        Set<T> seen    = new HashSet<>();
        Set<T> dupSet  = new LinkedHashSet<>();   // preserves insertion order

        for (T item : list) {
            if (!seen.add(item)) {   // add returns false if already present
                dupSet.add(item);
            }
        }
        return new ArrayList<>(dupSet);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PROGRAM 6: Sort Employees by Salary
    // ═══════════════════════════════════════════════════════════════════════
    static void sortBySalary(List<Employee> employees, boolean ascending) {
        employees.sort(ascending
            ? Comparator.comparingDouble(e -> e.salary)
            : Comparator.comparingDouble((Employee e) -> e.salary).reversed());
    }

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {

        System.out.println("========== Mock Coding Assessment ==========\n");

        // ── Program 1 ─────────────────────────────────────────────────────
        System.out.println("--- Program 1: Second Largest Number ---");
        int[][] testArrays = {
            {12, 35, 1, 10, 34, 1},
            {10, 10, 10},
            {5, 1},
            {100, -5, 50, 99}
        };
        for (int[] arr : testArrays) {
            try {
                System.out.printf("  Array: %-25s → 2nd largest: %d%n",
                                  Arrays.toString(arr), secondLargest(arr));
            } catch (RuntimeException e) {
                System.out.printf("  Array: %-25s → %s%n",
                                  Arrays.toString(arr), e.getMessage());
            }
        }

        // ── Program 2 ─────────────────────────────────────────────────────
        System.out.println("\n--- Program 2: Palindrome ---");
        String[] words = {"madam", "racecar", "hello", "A man a plan a canal Panama",
                          "Never odd or even", "Java", "level"};
        for (String w : words) {
            System.out.printf("  %-35s → %s%n", '"' + w + '"',
                              isPalindrome(w) ? "✅ Palindrome" : "❌ Not Palindrome");
        }

        // ── Program 3 ─────────────────────────────────────────────────────
        System.out.println("\n--- Program 3: Count Vowels ---");
        String[] sentences = {"Hello World", "Java Programming", "AEIOU", "rhythm"};
        for (String s : sentences) {
            System.out.printf("  %-20s → %d vowel(s)%n", '"' + s + '"', countVowels(s));
        }

        // ── Program 4 ─────────────────────────────────────────────────────
        System.out.println("\n--- Program 4: Reverse a Number ---");
        long[] numbers = {12345, 100, -9876, 1001, 0};
        for (long n : numbers) {
            System.out.printf("  %-10d → %d%n", n, reverseNumber(n));
        }

        // ── Program 5 ─────────────────────────────────────────────────────
        System.out.println("\n--- Program 5: Duplicate Elements ---");
        List<Integer> intList = Arrays.asList(1, 3, 4, 2, 3, 5, 1, 4, 6, 2, 7);
        System.out.println("  List       : " + intList);
        System.out.println("  Duplicates : " + findDuplicates(intList));

        List<String> strList = Arrays.asList("Alice", "Bob", "Alice", "Carol", "Bob", "Dave");
        System.out.println("  List       : " + strList);
        System.out.println("  Duplicates : " + findDuplicates(strList));

        // ── Program 6 ─────────────────────────────────────────────────────
        System.out.println("\n--- Program 6: Sort Employees by Salary ---");
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Alice",  75000),
            new Employee("Bob",    42000),
            new Employee("Carol",  90000),
            new Employee("David",  52000),
            new Employee("Eve",    68000)
        ));

        System.out.println("  Original:");
        employees.forEach(e -> System.out.println("    " + e));

        sortBySalary(employees, true);
        System.out.println("  Sorted Ascending:");
        employees.forEach(e -> System.out.println("    " + e));

        sortBySalary(employees, false);
        System.out.println("  Sorted Descending:");
        employees.forEach(e -> System.out.println("    " + e));
    }
}
