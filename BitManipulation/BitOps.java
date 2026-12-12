package BitManipulation;

public class BitOps {
//	A bit mask is simply a number whose 
//	binary bits are used to select, check, set, clear, or modify 
//	specific bits of another number.
	public static void convertIntToBin(int n) {
		int bin =0 ;
		while(n>0) {
			int d = n%2;
			bin = bin*10 + d ;
			n=n/2;
		}
		System.out.println(bin);
		// has to be reversed 
	}
	public static void convertIntString(int n) {
		String bin ="";
		for(int i=0 ;i<8;i++) {
			int d = n%2;
			bin = d+bin;
			n = n/2 ;
		}
		System.out.println(bin);
		System.out.println(bin.getClass());
		
	}
	public static void setIThBit(int n , int k) { 
		int mask = 1<<k;
		int temp = n | mask ;
		System.out.println(Integer.toBinaryString(temp));
		System.out.println(temp);
	}
	public static int getIthBit(int n , int k ) {
		int mask =  1<<k ;
		if((n&mask)!=0) {
			return 1 ;
		}
		return 0 ;
	}
	public static void clearIthBit(int n , int k ) {
		int mask = 1<<k;
		mask = ~mask ;
		System.out.println(Integer.toBinaryString((n&mask)));
		int value = n&mask ;
		System.out.println(value);
	}
	public static void updateIthBit(int n , int k , int newBit) {
		
	}
	public static void clearLastIBits(int n , int i ) {
		int mask = ~((1<<i)-1) ;
		n = n&mask;
		System.out.println("Clear last bits");
		System.out.println(String.format("%8s",Integer.toBinaryString(n)).replace(" ","0")) ;
		System.out.println(n);
	}
	public static void clearRangeOfBits(int n ) {
		
	}
	public static void main(String[] args) {
//		int n = 0b0101 ;
		int n = 5 ;
//		System.out.println(getIthBit(n, 1));
//		setIThBit(n	, 1);
//		convertIntToBin(5);
//		convertIntString(5);
//		clearIthBit(n, 0);
		clearLastIBits(15, 2);
	}
}
