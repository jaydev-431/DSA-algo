package Trie;

public class UniquePrefic {
	
	static class Node{
		Node[] arr = new Node[26];
		boolean eow = false ;
		int freq=0 ;
		Node(){
			for(int i=0;i<26;i++) {
				arr[i] = null; 
			}
			freq = 1 ;
		}
	}
	static Node root= new Node();
	
	static void insert(String s) {
		Node curr = root;
		for(int level =0 ;level<s.length();level++) {
			char ch = s.charAt(level);
			int index = ch-'a' ;
			if(curr.arr[index]==null) {
				curr.arr[index] = new Node();
			}else {
				curr.arr[index].freq++;
			}
			curr =  curr.arr[index];
		}		curr.eow = true ;
	}
	
	boolean search(String key) {
		Node curr = root ;
		for(int level =0 ;level<key.length();level++) {
			char ch = key.charAt(level);
			int index = ch-'a' ;
			if(curr.arr[index]==null) {
				return false; 
			}
			curr=curr.arr[index] ;
		}
		return curr.eow==true ;
	}
	
//	finding smallest prefix to find the string uniquely

	static String uniquePrefix(String key,Node curr,int level) {
		if(curr == null) {
			return ""; 
		}
		if(curr.freq==1) {
			return key.substring(0, level);
		}
		if(level==key.length()) {
			return key ;
		}
		return uniquePrefix(key, curr.arr[key.charAt(level)-'a' ] , level+1); 
	}
	
	
	public static void main(String args[]) {
		String[] arr = {
			    "zebra",
			    "dog",
			    "duck",
			    "dove",
			    "apple",
			    "ape",
			    "april",
			    "app"
			};
		Node curr = root ;
//		curr.freq = -1 ;
		for(int i=0 ;i<arr.length;i++) {
			insert(arr[i]);
		}
		String res[] = new String[arr.length];
		for(int i=0 ;i<arr.length;i++) {
			char ch = arr[i].charAt(0);
			int index = ch-'a' ;
			res[i] = uniquePrefix(arr[i],root.arr[index],1);
		}
		for(int i=0 ;i<arr.length;i++) {
			System.out.print(res[i]+" ");
			
		}
	}
	
		
}
