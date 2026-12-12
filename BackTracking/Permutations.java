package BackTracking;

public class Permutations {

	public static void permutation(String str , String ans) {
		if(str.length() ==0) {
			System.out.println(ans);
			return ;
//		I'm finished with this particular permutation() call. Go back to the place where this call was made.
		}
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			String n = str.substring(0, i) + str.substring(i+1, str.length());
			permutation(n, ans+ch);
		}
	}
	public static void main(String a[]) {
		String s = "Dev";
		permutation(s, "");
	}

}
