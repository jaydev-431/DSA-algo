package Arrays.Easy;

public class TwoSum {
	
	public static void merge(int[] arr, int low , int mid , int high) {
		int temp[] = new int[high-low+1];
		int p1 = low , p2 = mid+1 , k=0 ;
		while(p1<=mid && p2 <= high) {
			if(arr[p1] < arr[p2]) {
			temp[k] = arr[p1] ;
			p1++;
			}else {
				temp[k]= arr[p2] ;
				p2++;
			}
			k++ ;
		}
		while(p1<=mid) {
			temp[k++] = arr[p1++]; 
		}
		while(p2<=high) {
			temp[k++] = arr[p2++];
		}
		for(int i=0 ;i<temp.length ;i++) {
			arr[i+low] = temp[i];
		}
	}
		public static void sort(int[] arr , int low, int high) {
			if(low<high) {
				int mid = (low+high)/2 ;
				sort(arr,low, mid);
				sort(arr,mid+1 , high);
				merge(arr,low,mid,high);
			}
		}
		
		public static boolean twoSum(int[] arr , int k) {
			sort(arr,0,arr.length-1);
			int p1 = 0 , p2 = arr.length-1 ;
			while(p1<p2) {
				int sum = arr[p1] + arr[p2];
				if(sum == k) {
					return true ;
				}else if(sum<k) {
					p1++;
				}else if(sum > k) {
					p2--;
				}
			}
			return false ;
		}
	public static void main(String args[]) {
		int []arr = {9,0,2,4,8,0,3};
		int k = 11; 
		System.out.println(twoSum(arr, k));
	}
}
