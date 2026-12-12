package Stack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

public class NextGreaterElement {
	public static void display(int[] arr) {
		for(int i=0 ;i<arr.length ; i++) {
			System.out.print(arr[i] +" ");
		}
		System.out.println();
	}
	public static void next(ArrayList<Integer> list) {
		Stack<Integer> s = new Stack<Integer>();
//		ArrayList<Integer> result = new ArrayList<>();
		HashMap<Integer,Integer> map = new HashMap<>() ;
		int[] arr = new int[list.size()];
		int i=0 ;
		for(int n : list) {
			arr[i++] = n ;
		}
//		int[] result = new int[arr.length];
		for(i = arr.length -1 ;i>=0;i--) {
			while(!s.isEmpty() && s.peek() < arr[i]) {
				s.pop();
			}
			if(s.isEmpty()) {
				s.push(-1);
			}else {
			map.put(arr[i], s.peek());
			}
			s.push(arr[i]);
		}
		int[] result = new int[arr.length];
		for(i=0;i< arr.length ;i++) {
			result[i] = map.get(arr[i]);
		}
		display(result);
	}
	public static void main(String args[]) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(4);
		list.add(5);
		list.add(2);
		list.add(10);
		next(list);
	}
}
