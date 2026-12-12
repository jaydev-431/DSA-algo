package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class BinaryPermuatations {
	
//	public static void backT(int n , int m , StringBuilder sb ,List<String> list , int size) {
//		if(sb.length()==size) {
//			list.add(sb.toString());
//			return ;
//		}
//		if(n>0) {
//			
//			backT(n-1 , m , sb.append("1") ,list , size);
//			sb.deleteCharAt(sb.length()-1);
//			
//		}
//		if(m>0) {
//			
//			backT(n , m-1 , sb.append("0") ,list , size);
//			sb.deleteCharAt(sb.length()-1);
//			
//		}
//	}
//	

	public static void backT(int n , int m , StringBuilder sb ,List<String> list , int size) {
		if(sb.length()==size) {
			list.add(sb.toString());
			return ;
		}
		if(n>0) {
			sb.append("1");
			backT(n-1 , m , sb ,list , size);
			sb.deleteCharAt(sb.length()-1);
			
		}
		if(m>0) {
			sb.append("0");
			backT(n , m-1 , sb ,list , size);
			sb.deleteCharAt(sb.length()-1);
			
		}
	}
	public static void main(String args[]) {
		int n = 2 , m= 2 ;
		StringBuilder sb = new StringBuilder();
		List<String> list = new ArrayList<>();
		backT(n, m, sb, list, n+m);
		System.out.println(list);
	}
}
