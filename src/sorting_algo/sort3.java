package sorting_algo;

import java.util.Arrays;

public class sort3 {
	public static int [] insertion (int a[])
	{
		for (int i = 1; i < a.length; i++)
		{
			int curr = a[i];
			int prev = i - 1;
			while (prev >= 0 && a[prev] > curr)
			{
				a[prev +1] = a[prev];
				prev--;	
			}

			a[prev + 1]	= curr;	 
					
		}
		return a;
		
	}
	
	
	public static void main(String [] args)
	{
		int a[] = { 8,22,3,5,1};
		int [] x = insertion(a);
		System.out.println(Arrays.toString(x));
		
	}

}
