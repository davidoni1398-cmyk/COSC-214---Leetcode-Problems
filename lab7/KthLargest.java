import java.util.PriorityQueue;
public class KthLargest {
    private final PriorityQueue<Integer> minHeap=new PriorityQueue<>();
    private final int k;
    public KthLargest(int k,int[] nums) {
        if(k<1) throw new IllegalArgumentException();
        this.k=k;
        for(int num:nums) add(num);
    }
    public int add(int val) {
        minHeap.offer(val);
        if(minHeap.size()>k) minHeap.poll();
        return minHeap.peek();
    }
    public static void main(String[] args) {
        KthLargest stream=new KthLargest(3,new int[]{4,5,8,2});
        for(int x:new int[]{3,5,10,9,4}) System.out.println(stream.add(x));
    }
}
