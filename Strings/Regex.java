package Strings;

import java.util.HashMap;

public class Regex {

	public String mostCommonWord(String paragraph, String[] banned) {
        HashMap<String,Integer> map = new HashMap<>();
        paragraph = paragraph.replaceAll("[^a-zA-Z]", " ").toLowerCase();
//        Regex = 
        String[] arr =  paragraph.split("\\s+");
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],1);
            }else{
                map.put(arr[i],map.get(arr[i])+1);
            }
        }
        for(String sts:banned){
        map.remove(sts);
        }
        String ans ="";
        int max =0;
        for(String sts : map.keySet()){
            // if(sts==" "){
            //     continue;
            // }
            if( map.get(sts) > max){
                max = map.get(sts);
                ans = sts;
            }
        }
        return ans;
    }
	public static void main(String args[]) {
		String s = "Bob hit the ball";
	}
}
