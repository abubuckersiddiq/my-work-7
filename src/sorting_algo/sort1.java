package sorting_algo;

import java.util.Arrays;

public class sort1 {
																//BUBBLE SORT
	 public static int [] bubble(int [] a)
	 {
		 for (int i = 0; i < a.length-1; i++)
		 {
			 for(int j = 0 ; j < a.length-1-i; j++ )
			 {
				 //a.length-1-i == to minimise the iteration
				 //since in the first i = 0 j finds the last element which is the greatest
				 if(a[j] > a[j+1])
					//28 > 26
				 {
					 //SWAPPING
					 int temp = a[j];
					 a[j] = a[j+1];
					 a[j+1] = temp ;
				 }
			 }
		 }
		 return a;
	 }
	 
	 
	 public static void main(String [] args)
	 {
		 int a[] = { 28, 26, 29, 31,22,55,567,7,8,766,54,2};
		 int x[] = bubble(a);
		 System.out.println(Arrays.toString(x));
	 }
}
