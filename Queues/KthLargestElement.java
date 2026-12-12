package Queues;

import java.util.PriorityQueue;

public class KthLargestElement {

	public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int n:nums){
            pq.add(n);
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
	
	public String kthLargestNumber(String[] nums, int k) {
        PriorityQueue<String> pq = new PriorityQueue<>(
            (a,b)-> {
                if(a.length()!=b.length()){
                    return Integer.compare(a.length(),b.length());
                }
                return a.compareTo(b);
            });
            for(String str : nums){
                pq.add(str);
                if(pq.size()>k){
                    pq.poll();
                }
                
            }
            return pq.peek();
    }
	
}
