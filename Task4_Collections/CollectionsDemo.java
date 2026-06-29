import java.util.*;

/**
 * TASK-4: Collections Revision
 * Topics: ArrayList, HashSet, HashMap, Iterator
 * Operations: Create, Read, Update, Delete (CRUD)
 */
public class CollectionsDemo {

    // ── 1. ArrayList ─────────────────────────────────────────────────────────
    static void arrayListDemo() {
        System.out.println("===== ArrayList =====");

        List<String> employees = new ArrayList<>();

        // CREATE – add elements
        employees.add("Alice");
        employees.add("Bob");
        employees.add("Carol");
        employees.add("David");
        System.out.println("After add       : " + employees);

        // READ
        System.out.println("Element at [1]  : " + employees.get(1));
        System.out.println("Size            : " + employees.size());
        System.out.println("Contains 'Carol': " + employees.contains("Carol"));

        // UPDATE
        employees.set(1, "Bobby");
        System.out.println("After set[1]    : " + employees);

        // DELETE
        employees.remove("David");
        System.out.println("After remove    : " + employees);

        employees.remove(0);
        System.out.println("After remove[0] : " + employees);

        // Iterate with for-each
        System.out.print("For-each loop   : ");
        for (String e : employees) System.out.print(e + " ");
        System.out.println();

        // Iterate with Iterator
        System.out.print("Iterator        : ");
        Iterator<String> it = employees.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        // Sort
        employees.add("Anna");
        Collections.sort(employees);
        System.out.println("After sort      : " + employees);

        System.out.println();
    }

    // ── 2. HashSet ───────────────────────────────────────────────────────────
    static void hashSetDemo() {
        System.out.println("===== HashSet =====");

        Set<Integer> ids = new HashSet<>();

        // CREATE
        ids.add(101);
        ids.add(102);
        ids.add(103);
        ids.add(101);   // duplicate – ignored
        System.out.println("After add (dup 101): " + ids);

        // READ
        System.out.println("Contains 102  : " + ids.contains(102));
        System.out.println("Size          : " + ids.size());

        // DELETE
        ids.remove(102);
        System.out.println("After remove  : " + ids);

        // Iterator
        System.out.print("Iterator      : ");
        Iterator<Integer> it = ids.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        // Set operations (union, intersection)
        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("Union         : " + union);

        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection  : " + intersection);

        System.out.println();
    }

    // ── 3. HashMap ───────────────────────────────────────────────────────────
    static void hashMapDemo() {
        System.out.println("===== HashMap =====");

        Map<Integer, String> empMap = new HashMap<>();

        // CREATE
        empMap.put(101, "Alice");
        empMap.put(102, "Bob");
        empMap.put(103, "Carol");
        System.out.println("After put     : " + empMap);

        // READ
        System.out.println("Get key 102   : " + empMap.get(102));
        System.out.println("ContainsKey 103: " + empMap.containsKey(103));
        System.out.println("ContainsVal 'Bob': " + empMap.containsValue("Bob"));
        System.out.println("Size          : " + empMap.size());

        // UPDATE
        empMap.put(102, "Bobby");   // overwrite
        System.out.println("After update  : " + empMap);

        // DELETE
        empMap.remove(103);
        System.out.println("After remove  : " + empMap);

        // Iterate keySet
        System.out.println("Iterate keySet:");
        for (Integer key : empMap.keySet()) {
            System.out.println("  " + key + " → " + empMap.get(key));
        }

        // Iterate entrySet
        System.out.println("Iterate entrySet:");
        for (Map.Entry<Integer, String> entry : empMap.entrySet()) {
            System.out.println("  Key=" + entry.getKey() + ", Value=" + entry.getValue());
        }

        // getOrDefault
        System.out.println("getOrDefault(999): " + empMap.getOrDefault(999, "Not Found"));

        // putIfAbsent
        empMap.putIfAbsent(104, "Dana");
        empMap.putIfAbsent(102, "WillNotReplace");
        System.out.println("After putIfAbsent: " + empMap);

        System.out.println();
    }

    // ── 4. LinkedList & Stack & Queue (bonus) ────────────────────────────────
    static void linkedListDemo() {
        System.out.println("===== LinkedList as Queue/Stack =====");

        LinkedList<String> queue = new LinkedList<>();
        queue.offer("Task1");
        queue.offer("Task2");
        queue.offer("Task3");
        System.out.println("Queue         : " + queue);
        System.out.println("poll()        : " + queue.poll());   // FIFO
        System.out.println("Queue after   : " + queue);

        Deque<String> stack = new ArrayDeque<>();
        stack.push("PageA");
        stack.push("PageB");
        stack.push("PageC");
        System.out.println("Stack         : " + stack);
        System.out.println("pop()         : " + stack.pop());    // LIFO
        System.out.println("Stack after   : " + stack);

        System.out.println();
    }

    public static void main(String[] args) {
        arrayListDemo();
        hashSetDemo();
        hashMapDemo();
        linkedListDemo();
    }
}
