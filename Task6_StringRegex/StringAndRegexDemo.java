import java.util.regex.*;

/**
 * TASK-6: String & Regex Revision
 * Topics: String Methods, StringBuilder, Regular Expressions
 * Validations: Email and Password
 */
public class StringAndRegexDemo {

    // ─── Regex Patterns ──────────────────────────────────────────────────────
    // Email  : must have local@domain.tld structure
    static final String EMAIL_REGEX =
        "^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$";

    // Password: min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char
    static final String PASSWORD_REGEX =
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

    // ─── Validation Methods ───────────────────────────────────────────────────
    static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    static boolean isValidPassword(String password) {
        return password != null && password.matches(PASSWORD_REGEX);
    }

    // ─── String Methods Demo ─────────────────────────────────────────────────
    static void stringMethodsDemo() {
        System.out.println("===== String Methods =====");

        String s = "  Hello, Java World!  ";
        System.out.println("Original         : '" + s + "'");
        System.out.println("length()         : " + s.length());
        System.out.println("trim()           : '" + s.trim() + "'");
        System.out.println("toUpperCase()    : " + s.trim().toUpperCase());
        System.out.println("toLowerCase()    : " + s.trim().toLowerCase());
        System.out.println("charAt(7)        : " + s.trim().charAt(7));
        System.out.println("indexOf('J')     : " + s.trim().indexOf('J'));
        System.out.println("substring(7,11)  : " + s.trim().substring(7, 11));
        System.out.println("replace('Java','Python'): "
                           + s.trim().replace("Java", "Python"));
        System.out.println("contains('World'): " + s.contains("World"));
        System.out.println("startsWith('  He'): " + s.startsWith("  He"));
        System.out.println("endsWith('!  ')  : " + s.endsWith("!  "));
        System.out.println("isEmpty()        : " + s.isEmpty());
        System.out.println("isBlank()        : " + s.isBlank());

        // split
        String csv = "Alice,Bob,Carol,David";
        String[] parts = csv.split(",");
        System.out.print("split(',')       : ");
        for (String p : parts) System.out.print("[" + p + "] ");
        System.out.println();

        // join
        String joined = String.join(" | ", parts);
        System.out.println("String.join      : " + joined);

        // String comparison
        String a = "hello";
        String b = "HELLO";
        System.out.println("equals()         : " + a.equals(b));
        System.out.println("equalsIgnoreCase(): " + a.equalsIgnoreCase(b));
        System.out.println("compareTo()      : " + a.compareTo(b));

        // String.format
        String formatted = String.format("ID: %05d | Name: %-10s | Salary: %,.2f",
                                         42, "Alice", 75000.5);
        System.out.println("String.format    : " + formatted);

        // repeat (Java 11+)
        System.out.println("repeat(3)        : " + "Ha".repeat(3));

        System.out.println();
    }

    // ─── StringBuilder Demo ───────────────────────────────────────────────────
    static void stringBuilderDemo() {
        System.out.println("===== StringBuilder =====");

        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append(", ");
        sb.append("Java");
        sb.append("!");
        System.out.println("append()         : " + sb);

        sb.insert(5, " Beautiful");
        System.out.println("insert(5,...)    : " + sb);

        sb.replace(6, 15, "Awesome");
        System.out.println("replace(6,15,...): " + sb);

        sb.delete(5, 13);
        System.out.println("delete(5,13)     : " + sb);

        sb.reverse();
        System.out.println("reverse()        : " + sb);

        sb.reverse();   // back to normal
        System.out.println("length()         : " + sb.length());
        System.out.println("charAt(0)        : " + sb.charAt(0));
        System.out.println("indexOf('Java')  : " + sb.indexOf("Java"));

        // Performance: concatenate 1,000,000 times
        long t1 = System.currentTimeMillis();
        StringBuilder fast = new StringBuilder();
        for (int i = 0; i < 100_000; i++) fast.append("x");
        long t2 = System.currentTimeMillis();
        System.out.println("StringBuilder 100k appends: " + (t2 - t1) + "ms");

        System.out.println();
    }

    // ─── Regex Demo ───────────────────────────────────────────────────────────
    static void regexDemo() {
        System.out.println("===== Regular Expressions =====");

        // Digit check
        System.out.println("'12345'.matches('\\\\d+')  : " + "12345".matches("\\d+"));
        System.out.println("'123a5'.matches('\\\\d+')  : " + "123a5".matches("\\d+"));

        // Find all words starting with capital
        String text = "Alice and Bob went to New York";
        Pattern p = Pattern.compile("\\b[A-Z][a-z]+");
        Matcher m = p.matcher(text);
        System.out.print("Capital-start words: ");
        while (m.find()) System.out.print("[" + m.group() + "] ");
        System.out.println();

        // Replace all digits
        String str = "Phone: 987-654-3210, Alt: 123-456-7890";
        String masked = str.replaceAll("\\d", "*");
        System.out.println("Mask digits      : " + masked);

        // Email & Password validation
        System.out.println();
        System.out.println("--- Email Validation ---");
        String[] emails = {
            "user@example.com",
            "first.last@company.org",
            "invalid-email",
            "missing@dot",
            "user@.com",
            "user@domain.co.in"
        };
        for (String email : emails) {
            System.out.printf("  %-30s → %s%n", email,
                              isValidEmail(email) ? "✅ Valid" : "❌ Invalid");
        }

        System.out.println();
        System.out.println("--- Password Validation ---");
        System.out.println("Rules: min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special (@#$%^&+=!)");
        String[] passwords = {
            "Password1!",
            "short1!A",
            "alllowercase1!",
            "ALLUPPERCASE1!",
            "NoSpecialChar1",
            "NoDigit!Pass",
            "Str0ng@Pass!"
        };
        for (String pw : passwords) {
            System.out.printf("  %-20s → %s%n", pw,
                              isValidPassword(pw) ? "✅ Valid" : "❌ Invalid");
        }
    }

    public static void main(String[] args) {
        stringMethodsDemo();
        stringBuilderDemo();
        regexDemo();
    }
}
