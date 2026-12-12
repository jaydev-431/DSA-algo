package Arrays;
import java.io.*;
import java.util.*;

public class FirstMissingPositive {

    public static void validate(int[] arr) {
        for(int i=0;i<arr.length;i++){
            if(arr[i] > arr.length || arr[i] <=0 ){
                arr[i] = arr.length + 1 ;
            }
        }
        for(int i=0 ;i<arr.length ;i++){
            int num = Math.abs(arr[i]);
            if(num >0 && num <= arr.length){
                arr[num-1] = -Math.abs(arr[num-1]);
            }
        }
        int i=0;
        for( i=0 ;i<arr.length;i++){
            if(arr[i]> 0){
                System.out.println(i+1);
                // break ;
                return ;
            }
        }
            System.out.println(i+1);
    }
    public static void main(String[] args) {
   
      Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      while(t>0){
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0 ;i<n;i++){
            arr[i] = sc.nextInt();
        }
        validate(arr) ;
        t--;
      }
    }
    
}