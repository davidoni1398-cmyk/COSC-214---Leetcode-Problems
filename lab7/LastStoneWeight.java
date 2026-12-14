import java.util.*;
public class LastStoneWeight {
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        for(int stone:stones) maxHeap.offer(stone);
        while(maxHeap.size()>1) {
            int first=maxHeap.poll(),second=maxHeap.poll();
            if(first!=second) maxHeap.offer(first-second);
        }
        return maxHeap.isEmpty()?0:maxHeap.peek();
    }
    public static void main(String[] args) {
        System.out.println(lastStoneWeight(new int[]{2,7,4,1,8,1}));
    }
}
