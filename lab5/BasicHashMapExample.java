import java.util.HashMap;
public class BasicHashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");
        System.out.println(students.get(101));
        students.put(102, "Robert");
        students.remove(103);
        System.out.println(new java.util.TreeMap<>(students));
    }
}
