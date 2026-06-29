import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * TASK-8: File Handling Revision
 * Topics: File Creation, Reading, Writing, BufferedReader
 * Assignment: Store and retrieve employee records
 */
public class FileHandlingDemo {

    static final String FILE_PATH = "employees.txt";
    static final String CSV_PATH  = "employees.csv";

    // ─── Model ────────────────────────────────────────────────────────────────
    static class EmpRecord {
        int    id;
        String name;
        String department;
        double salary;

        EmpRecord(int id, String name, String department, double salary) {
            this.id = id; this.name = name;
            this.department = department; this.salary = salary;
        }

        String toCSV() {
            return id + "," + name + "," + department + "," + salary;
        }

        static EmpRecord fromCSV(String line) {
            String[] p = line.split(",");
            return new EmpRecord(Integer.parseInt(p[0].trim()),
                                 p[1].trim(), p[2].trim(),
                                 Double.parseDouble(p[3].trim()));
        }

        @Override
        public String toString() {
            return String.format("ID:%-3d | %-12s | %-12s | ₹%.0f",
                                 id, name, department, salary);
        }
    }

    // ─── 1. Write (FileWriter) ────────────────────────────────────────────────
    static void writeEmployees(List<EmpRecord> list) throws IOException {
        try (FileWriter fw = new FileWriter(FILE_PATH);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write("=== Employee Records ===");
            bw.newLine();
            for (EmpRecord e : list) {
                bw.write(e.toString());
                bw.newLine();
            }
            System.out.println("✅ Wrote " + list.size() + " records to " + FILE_PATH);
        }
    }

    // ─── 2. Read (BufferedReader) ─────────────────────────────────────────────
    static void readEmployees() throws IOException {
        System.out.println("\n--- Reading from " + FILE_PATH + " ---");
        try (FileReader fr = new FileReader(FILE_PATH);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    // ─── 3. CSV Write ─────────────────────────────────────────────────────────
    static void writeCSV(List<EmpRecord> list) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_PATH))) {
            pw.println("id,name,department,salary");
            for (EmpRecord e : list) pw.println(e.toCSV());
            System.out.println("✅ CSV written to " + CSV_PATH);
        }
    }

    // ─── 4. CSV Read ─────────────────────────────────────────────────────────
    static List<EmpRecord> readCSV() throws IOException {
        List<EmpRecord> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_PATH))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header
                result.add(EmpRecord.fromCSV(line));
            }
        }
        System.out.println("✅ Read " + result.size() + " records from CSV");
        return result;
    }

    // ─── 5. Append to file ───────────────────────────────────────────────────
    static void appendEmployee(EmpRecord e) throws IOException {
        try (FileWriter fw = new FileWriter(FILE_PATH, true);  // true = append mode
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(e.toString());
            bw.newLine();
            System.out.println("✅ Appended: " + e.name);
        }
    }

    // ─── 6. File metadata (java.io.File) ─────────────────────────────────────
    static void fileMetadata(String path) {
        File f = new File(path);
        System.out.println("\n--- File Metadata: " + path + " ---");
        System.out.println("Exists       : " + f.exists());
        System.out.println("Readable     : " + f.canRead());
        System.out.println("Writable     : " + f.canWrite());
        System.out.println("Size (bytes) : " + f.length());
        System.out.println("Absolute path: " + f.getAbsolutePath());
    }

    // ─── 7. NIO (Java 7+) ────────────────────────────────────────────────────
    static void nioDemo(List<EmpRecord> list) throws IOException {
        Path nioPath = Paths.get("employees_nio.txt");

        // Write all lines at once
        List<String> lines = new ArrayList<>();
        lines.add("--- NIO Employee Records ---");
        for (EmpRecord e : list) lines.add(e.toString());
        Files.write(nioPath, lines);
        System.out.println("\n✅ NIO write complete: " + nioPath);

        // Read all lines at once
        List<String> read = Files.readAllLines(nioPath);
        System.out.println("NIO read (" + read.size() + " lines):");
        read.forEach(l -> System.out.println("  " + l));

        // Delete
        Files.deleteIfExists(nioPath);
        System.out.println("Deleted " + nioPath);
    }

    public static void main(String[] args) {

        System.out.println("========== File Handling Demo ==========\n");

        // Sample data
        List<EmpRecord> employees = Arrays.asList(
            new EmpRecord(101, "Alice",   "Engineering", 75000),
            new EmpRecord(102, "Bob",     "HR",          42000),
            new EmpRecord(103, "Carol",   "Finance",     68000),
            new EmpRecord(104, "David",   "Marketing",   52000)
        );

        try {
            // 1. Write plain text
            writeEmployees(employees);

            // 2. Read back
            readEmployees();

            // 3. Append a new employee
            System.out.println("\n--- Appending new employee ---");
            appendEmployee(new EmpRecord(105, "Eve", "Engineering", 85000));

            // 4. Read again to see appended record
            readEmployees();

            // 5. CSV operations
            System.out.println("\n--- CSV Operations ---");
            writeCSV(employees);
            List<EmpRecord> fromCSV = readCSV();
            System.out.println("Records loaded from CSV:");
            fromCSV.forEach(e -> System.out.println("  " + e));

            // 6. File metadata
            fileMetadata(FILE_PATH);
            fileMetadata(CSV_PATH);

            // 7. NIO demo
            nioDemo(employees);

            // Clean up
            new File(FILE_PATH).delete();
            new File(CSV_PATH).delete();
            System.out.println("\n✅ Cleanup done.");

        } catch (IOException e) {
            System.out.println("❌ File error: " + e.getMessage());
        }
    }
}
