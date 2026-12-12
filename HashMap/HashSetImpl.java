package HashMap;

import java.util.*;
public class HashSetImpl {
	
	
public static void main(String args[]) {
	
	HashSet<String> set = new HashSet<>();
	set.add("khammam");
	set.add("hyderabad");
	set.add("vijayawada");
	
	Iterator<String> it = set.iterator();
	
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	
}
}
