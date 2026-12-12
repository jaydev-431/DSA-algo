package Strings;

public class StringMethods {

	public static void main(String args[]) {
		String s = "I am Jayadev Sreevatsal , 2400030431" ;
		System.out.println(s.contains("Jayadev"));
		System.out.println(s.startsWith("I am"));
		System.out.println(s.endsWith("30431"));
		System.out.println(s.length());
		String up = s.substring(5);
		System.out.println(up);
		String lp = s.substring(5, 11);
		System.out.println(lp);
		String lw = s.toLowerCase();
		String uc = s.toUpperCase();
		System.out.println(lw);
		System.out.println(uc);
		System.out.println(s.indexOf('S'));
		System.out.println("Last occurance :"+ s.lastIndexOf('a'));
		String t = "apple";
		t.replace('p', 'a');
		System.out.println(t);
		String space = "             w           ";
		System.out.println(space.trim());
		
	}
}
