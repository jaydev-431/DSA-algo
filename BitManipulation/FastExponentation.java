package BitManipulation;

public class FastExponentation {

	public static void exponent(int a,int n) {
		int ans =1 ;
		while(n>0) {
			int t = (n&1);
			if(t!=0) {
				ans = ans*a ;
			}
			n = n>>1;
			a = a*a ;
		}
		System.out.println(ans);
	}
		public static void main(String args[]) {
			int a = 5 , n = 3  ;
				exponent(a, n);
		}
}
