package Heap;

import java.util.ArrayList;
import java.util.List;

public class MaxHeap {

	
	        List<Integer> list ;
	        MaxHeap(int[] nums){
	            list = new ArrayList<>() ;
	            for(int n : nums){
	                list.add(n);
	                validate();
	            }
	        }
	        void add(int n){
	            list.add(n);
	            validate();
	        }
	        void validate(){
	            int x = list.size()-1;
	            while(x>0){
	                int par = (x-1)/2 ;
	                if(list.get(x)>list.get(par)){
	                    int temp = list.get(par);
	                    list.set(par , list.get(x));
	                    list.set(x,temp);
	                    x = par ;
	                }else{
	                    break ;
	                }
	            }
	        }
	        void delete(int index){
	            int n = list.get(index);
	            int last = list.get(list.size()-1);
	            list.set(index , last);
	            list.set(list.size()-1 , n);
	            list.remove(list.size()-1);
	            heapifyUp(index);
	            heapifyDown(index);
	        }
	        void heapifyUp(int index){
	            while(index>0){
	                int par = (index-1)/2 ;
	                if(list.get(par) < list.get(index)){
	                    int temp = list.get(par);
	                    list.set(par ,list.get(index));
	                    list.set(index , temp);
	                    index = par ;
	                }else{
	                    break; 
	                }
	            }
	        }
	        void heapifyDown(int index){
	            int left = (2*index)+1;
	            int right = (2*index)+2 ;
	            int maxIndex = index ;
	            if(left< list.size() && list.get(left) > list.get(maxIndex)){
	                maxIndex = left;
	            }
	            if(right< list.size() && list.get(right) > list.get(maxIndex)){
	                maxIndex = right ;
	            }
//	            stopping condition , if heap is satisfied there will on change in maxIndex.
	            if(maxIndex==index){
	                return ;
	            }
	            int temp = list.get(index);
	            list.set(index , list.get(maxIndex));
	            list.set(maxIndex , temp);
	            heapifyDown(maxIndex);
	        }
	        int deleteMax(){
	            int n = list.get(0);
	            delete(0);
	            return n;
	        }
	        void heapify(int index, int size) {
	        	int left = 2*index+1;
	        	int right = 2*index+2 ;
	        	int min = index ;
	        	if(left < size && list.get(left) > list.get(min) ) {
	        		min = left ;
	        	}
	        	if(right < size && list.get(right) > list.get(min)) {
	        		min = right ;
	        	}
	        	if(min==index) {
	        		return ;
	        	}
	        	int temp = list.get(index);
	        	list.set(index, list.get(min));
	        	list.set(min, temp);
	        	heapify(min, size);
	        }
	        
	        void HeapSort() {
	        	int n = list.size();
	        	for(int i= n-1 ;i>0;i--) {
	        		int temp = list.get(0);
	        		list.set(0, list.get(i));
	        		list.set(i, temp);
	        	
	        		heapify(0,i);
	        	}
	        }
	        
	        
	        int perform(){
	            if(list.size()==0){
	                return 0;
	            }
	            if(list.size() ==1 ){
	                return list.get(0);
	            }
	            int y = deleteMax();
	            int x = deleteMax();
	           
	            int result ;
	            if(x==y){
	                result =0 ;
	            }else {
	                result = y-x ;
	            }
	            if(result!=0){
	                add(result);
	                validate();
	            }
	            return perform();
	        }
	    
	    public int lastStoneWeight(int[] stones) {
	        MaxHeap h = new MaxHeap(stones);
	        int ans = h.perform();
	        return ans ;
	    }
	    
//	    public static void 
	    
	public static void main(String args[]) {
		
	}
}
