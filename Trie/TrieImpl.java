package Trie;

public class TrieImpl {

	static class Node{
		Node[] children =new Node[26];
		boolean endOfWord =false;
		Node(){
			for(int i=0 ;i<26;i++) {
				children[i] = null;
			}
			
		}
	}
	
	static Node root = new Node();
//	TC:- O(L) , L- length of the longest word 
	public static void insert(String word) {
		Node curr = root ;
		for(int level=0 ;level<word.length();level++) {
			char ch = word.charAt(level);
			int index = ch-'a'; 
			if(curr.children[index]==null) {
				curr.children[index] = new Node() ; 
			}
				curr = curr.children[index];
			
		}
		curr.endOfWord = true ;
	}
	
//	TC:- O(L) 
	public static boolean search(String key) {
		Node curr = root;
		for(int level=0;level<key.length();level++) {
			int index = key.charAt(level) -'a';
			if(curr.children[index]==null) {
				return false ;
			}
			curr = curr.children[index];
		}
		return curr.endOfWord == true ;
	}
	public static void main(String args[]) {
//		String[] words = {"the","are","their","there","any"};
//		for(int i=0 ;i<words.length;i++) {
//			insert(words[i]);
//		}
		
//		System.out.println(search("there"));
//		String k = "ababa"; // ans = 10 ;
		TrieImpl ip = new TrieImpl();
//		int c = ip.coutnUniqueString(k);
//		System.out.println(c);
		
		String[] arr = {"a","banana","ap","app","appl","apple","apply"};
		for(int i =0; i< arr.length ;i++ ) {
			insert(arr[i]);
		}
		int length = ip.longestWordWithAllPrefixes(arr);
		System.out.println(length);
	}
	
	boolean startsWith(String key) {
		Node curr = root ;
		for(int i=0 ;i<key.length();i++) {
			char ch = key.charAt(i);
			int index = ch-'a' ;
			if(curr.children[index]==null) {
				return false;
			}
			curr = curr.children[index]; 
		}
		return true ;
	}
	
	int countNodes(Node root ) {
		if(root ==null) {
			return 0 ;
		}
		int c =0  ;
		for(int i=0 ;i<26 ; i++) {
			if(root.children[i]!=null) {
			 c+=	countNodes(root.children[i]);
			}
		}
		return c+1;
	}
	
	int coutnUniqueString(String s) {
		Node curr = root ;
		for(int i=0 ;i<=s.length();i++) {
			String suffix = s.substring(i);
			insert(suffix);
		}
		int c = countNodes(curr);
		return c ;
	}
	
	int  longestWordWithAllPrefixes(String[] arr) {
		int max = 0 ;
		String l = "" ;
		for(int i=0 ;i<arr.length;i++) {
			Node curr = root ; 
			int temp =0 ;
			String str = arr[i] ;
			for(int j=0;j<str.length() ;j++) {
				char ch = str.charAt(j) ;
				int index = ch - 'a' ;
				if(curr.children[index]==null) {
					break ;
				}
				
				curr = curr.children[index] ;
				if(curr.endOfWord) {
					temp++;
					
				}else {
					break ;
				}
				if(temp==str.length()) {
				max = Math.max(max, temp);
				l = str ;
				}
			}
		}
		System.out.println(l);
		return max ;
	}
	
}
