import java.util.*;
public class HeapExercises {
    public static List<Integer> sortedOutput(int[] a) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(int x:a) q.offer(x);
        List<Integer> out=new ArrayList<>();
        while(!q.isEmpty()) out.add(q.poll());
        return out;
    }
    public static int findMaximum(int[] a) {
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        for(int x:a) q.offer(x);
        return q.element();
    }
    public static List<Integer> kSmallest(int[] a,int k) {
        if(k<0 || k>a.length) throw new IllegalArgumentException();
        PriorityQueue<Integer> q=new PriorityQueue<>();
        for(int x:a) q.offer(x);
        List<Integer> out=new ArrayList<>();
        for(int i=0;i<k;i++) out.add(q.poll());
        return out;
    }
    public static List<Integer> kLargest(int[] a,int k) {
        if(k<0 || k>a.length) throw new IllegalArgumentException();
        PriorityQueue<Integer> q=new PriorityQueue<>();
        for(int x:a) {
            q.offer(x);
            if(q.size()>k) q.poll();
        }
        List<Integer> out=new ArrayList<>();
        while(!q.isEmpty()) out.add(q.poll());
        Collections.reverse(out);
        return out;
    }
    public static void main(String[] args) {
        PriorityQueue<Integer> q=new PriorityQueue<>();
        for(int x:new int[]{10,4,15,2}) {
            q.offer(x);
            System.out.println("Heap: "+q+" Root: "+q.peek());
        }
        int[] a={4,2,7,1};
        System.out.println(sortedOutput(a));
        System.out.println(findMaximum(a));
        System.out.println(kSmallest(a,2));
        System.out.println(kLargest(a,2));
    }
}
