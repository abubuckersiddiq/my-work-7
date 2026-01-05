package assignment;
import java.util.*;
public class ass4 {
	public static int[] reverse (int a[] )
	{					
										//int a[] = {58, 54,87 , 42, 51};
		//											o/p: [15, 24, 78, 45, 85]
		
		
		int x = 0, sum = 0;
		int res[] = new int [a.length];
		for (int i = a.length- 1; i >= 0 ; i-- )
		{
			sum = 0 ;
			for(int j = 0; j<a[ i ] ; j++)
			{
				
				int digit = a[i] % 10;
				sum = (sum * 10) + digit;
				a[i] = a[i] / 10;
				
					
			}
			res[x++] = sum;
			
		}
		return res;
	}
	
	
	
	public static void main (String [] args)
	{
		int a[] = {58, 54,87 , 42, 51};
		System.out.println(Arrays.toString(a));
		int res1[] = reverse(a);
		System.out.println(Arrays.toString(res1));
		
	}
}
