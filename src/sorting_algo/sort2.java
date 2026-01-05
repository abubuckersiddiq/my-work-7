package sorting_algo;

import java.util.Arrays;

public class sort2 {
														//SELECTION SORTING
	public static int [] selection( int a[])
	{
		for (int i = 0; i <a.length-1; i++)
		{
			int s = i;
			for(int j = i ; j< a.length; j++)
			{
				
				//8,1,4,
				if(a[j] < a[s])
				{
					s = j;
					//s will contain the minimum index in that list
					
				}
			}
			int temp = a[i];
			a[i] = a[s];
			a[s] = temp;
		}
		return a;
		
	}
	
	public static void main(String [] args)
	{
		int a[] = { 8,1,14,2,4,3,7,-3,-4};
		int x[] = selection(a);
		System.out.println(Arrays.toString(x));
	}


}
