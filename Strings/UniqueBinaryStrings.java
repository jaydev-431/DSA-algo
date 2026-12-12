package Strings;

public class UniqueBinaryStrings {
	  public static String findDifferentBinaryString(String[] nums) {
	        StringBuilder sb = new StringBuilder();
	        for(int i=0 ;i<nums.length;i++){
	            if(nums[i].charAt(i)=='0'){
	                sb.append('1');
	            }else{
	                sb.append('0');
	            }
	        }
	        return sb.toString();
	    }
	  public static void main(String args[]) {
		  String[] nums = {"10","01"};
		  System.out.println(findDifferentBinaryString(nums));
	  }
}
