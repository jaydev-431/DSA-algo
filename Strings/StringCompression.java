package Strings;

public class StringCompression {
	  public String compressedString(String word) {
	        StringBuilder sb = new StringBuilder();
	        for(int i=0;i<word.length();i++){
	            char ch = word.charAt(i);
	            int count=1;
	            int j=i+1;
	            while(j<word.length()&&ch==word.charAt(j)){
	                if(count==9){
	                    break;
	                }
	                count++;
	                j++;
	            }
	            sb.append(count);
	            sb.append(ch);
	            i=j-1;
	         
	        }
	        return sb.toString();
	    }
	 public static int compress(char[] chars) {
	        int indx=0;
	       for(int i=0;i<chars.length;i++){
	            char ch = chars[i];
	            int count=1;
	            int j =i;
	            while(j+1<chars.length && ch==chars[j+1]){
	                count++;
	                j++;
	            }
	            chars[indx++] = ch;
	            if(count>1){
	            String n = String.valueOf(count);
	            for(char c :n.toCharArray()){
	            chars[indx++] = c;
	            }
	            }
	            i=j;
	       }
	       return indx;
	    }
public static void main(String args[]) {
	char[] arr = {'a','a','r','r','d'};
	int count = compress(arr);
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	System.out.println(count);
	
}
}
