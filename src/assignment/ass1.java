package assignment;

import java.util.Arrays;

public class ass1 {
	public static int  count (int [] a)
	{
		int count = 0;
		for (int i = a.length - 1 ; i >= 0 ; i-- )
		{
			if(a[i] % 2 == 0)
			{
				count++;
				
			}
			else if ( a[i] % 2 != 0)
			{
				break;
			}
		}
		return count;
	}
	
//	public static int [] oddcome(int a[] , int count)
//	{
//		int x = 0;
//		int count1 = a.length - count;
//		int res [] = new int [ a.length - count];
//		for (int i = a.length-1 ; i>=0; i--  )
//		{
//			if(a[i] % 2 != 0)
//			{
//				for(int j = 0; j<count1; j++)
//				{
//					res[x] = a[j];
//					x++;
//					
//				}
//				break;
//			}
//		}
//		return res;
//	}
	
	public static int[] oddcome(int[] a, int count) {
	    int len = a.length - count;
	    int[] res = new int[len];
	    for (int i = 0; i < len; i++) {
	        res[i] = a[i];
	    }
	    return res;
	}

	
	
	
	
	
	
	public static void main(String [] args)
	{
		int [] a = {4,2,1,4,2,6};
		int count = count(a);
		int x[] = oddcome(a, count);
		System.out.println(Arrays.toString(x));
	}
}
