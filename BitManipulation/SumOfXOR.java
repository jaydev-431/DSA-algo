package BitManipulation;

public class SumOfXOR {

//	fast exponentiation
	public static long power(long n) {
		long t = n ;
		int mod = (int) 1e9+7 ;
		long a =2 ;
		long ans = 1 ;
		while(t>0) {
			if((t&1)==1) {
			ans = ans * a ; 	
			}
			a = (a*a)%mod ;
			t =t>>1 ;
		}
		return ans;
	}
//	
	public static long XORSum(long n) {
			return power(n-1);
	}
	public static void main(String args[]) {
		long n = 10 ; 
		System.out.println(XORSum(n));
	}
}
