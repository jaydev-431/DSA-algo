package HashMap;
import java.util.*;
public class UnionAndIntersectionImpl {
	public static void Intersection(HashSet<Integer> set1 ,HashSet<Integer> set2 ) {
		for(int n : set2) {
			if(set1.contains(n)) {
				System.out.print(n+" ");
			}
		}
		System.out.println();
	}
	public static void Union(HashSet<Integer> set1 , HashSet<Integer> set2  ) {
		HashSet<Integer> set3 = new HashSet<>();
		for(int n : set1) {
			set3.add(n);
		}
		for(int n : set2) {
			set3.add(n);
		}
		System.out.println(set3);
	}
	public static void main(String args[]) {
	HashSet<Integer> set1= new HashSet<>();
	HashSet<Integer> set2 = new HashSet<>();
	set1.add(1);
	set1.add(2);
	set1.add(3);
	set1.add(4);
	set1.add(5);
	set2.add(7);
	set2.add(6);
	set2.add(5);
	set2.add(4);
	set2.add(3);
	set2.add(2);
	set2.add(1);
	Union(set1 , set2);
	Intersection(set1, set2);
  }
}
