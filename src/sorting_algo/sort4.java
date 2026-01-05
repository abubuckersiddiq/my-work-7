package sorting_algo;

import java.util.Arrays;

public class sort4 {
													//MERGE SORT
	public static void main(String [] args)
	{
		int a[] = { 8,2,1,4,7,6,3};
		System.out.println(Arrays.toString(a));
		divide(a,0,a.length-1);
		
		System.out.println(Arrays.toString(a));
		
	}
	
	
	
	
	public static void divide(int [] a , int l , int h) {
		//when we cannot divide\
		if(l== h)
		{
			return ;
			
		}
		int mid = (l + h) / 2;
		//divide left
		divide(a, l, mid);
		
		//divide right
		divide(a,mid + 1, h);
		merge( a, l, mid ,h);
		
	}
	public static void merge(int a[], int l, int mid, int h) {
	    int left = l, right = mid + 1;
	    int[] k = new int[a.length]; // Use only needed size
	    int x = 0;

	    // Merge the two halves
	    while (left <= mid && right <= h) {
	        if (a[left] <= a[right]) {
	            k[x++] = a[left++];
	        } else {
	            k[x++] = a[right++];
	        }
	    }

	    // Copy remaining elements from left half
	    while (left <= mid) {
	        k[x++] = a[left++];
	    }

	    // Copy remaining elements from right half
	    while (right <= h) {
	        k[x++] = a[right++];
	    }

	    // Copy sorted data back to original array
	    x = 0;
	    for (int i = l; i <= h; i++) {
	        a[i] = k[x++];
	    }
	}

}
