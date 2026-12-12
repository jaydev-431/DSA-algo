package Strings;
import java.util.*;
public class AddStrings {
	
	public static String addString(String num1 , String num2) {
		int i=num1.length()-1;
		int j = num2.length()-1;
		int carry=0;
		StringBuilder sb = new StringBuilder();
		while(i>=0 || j>=0 || carry!=0) {
			int digit1 = i>=0?num1.charAt(i)-'0':0;
			int digit2 = j>=0?num2.charAt(j)-'0':0;
			int sum = digit1+digit2+carry;
			if(sum>9) {
				carry = sum/10;
				sum = sum%10;
			}
			sb.append(sum);
			i--;
			j--;
		}
		return sb.reverse().toString();
	}

	public static void main(String args[]) {
		String num1 = "1234";
		String num2 = "2334";
		System.out.println(addString(num1, num2));
		System.out.println(addString(num1, num2).getClass());
		System.out.println(addString(num1, num2).getClass().getSimpleName());
	}
}
