package Strings;

public class ReverseCharacters {

	
	    public static String reverseOnlyLetters(String s) {
	        char[] arr = s.toCharArray();
	        int left =0 , right = arr.length-1 ;
	        while(left<=right){
	            if(!Character.isLetter(arr[left])){
	                left++;
	            }
	           else if(!Character.isLetter(arr[right])){
	                right--;
	            }else{
	                char temp = arr[left];
	                arr[left]=arr[right];
	                arr[right] = temp;
	                left++;
	                right--;
	            }

	        }
	        // for(int i=0;i<s.length();i++){
	        //     char ch = s.charAt(i);
	        //     if(Character.isLetter){

	        //     }
	        String sb = new String(arr);
	        return sb;

	        }
	    public static void main(String args[]) {
	    	String s = "c@r$tygd%e";
	    	System.out.println(reverseOnlyLetters(s));
	    }

}
