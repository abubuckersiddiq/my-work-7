package new_pakacage;

import java.util.Arrays;

public class p4 {
	
	public static void nLargest (int a[], int n)
	{
		Arrays.sort(a);
		int k =1;
		for (int i = a.length-1 ; i>0; i--)
		{
			if(k == n)
			{
				System.out.println("Result:"+ a[i]);
				return;
			}
			
			if(a[i] != a[i-1])
			{
				
			}
			
			
			if(k == n)
			{
				System.out.println("result");
			}
		}
		
	}

}
