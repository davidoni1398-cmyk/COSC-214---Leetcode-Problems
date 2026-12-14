import java.util.HashSet;
public class FirstDuplicate {
    public static Integer firstDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) return num;
        }
        return null;
    }
    public static void main(String[] args) {
        System.out.println(firstDuplicate(new int[]{3,1,4,2,5,3}));
    }
}
