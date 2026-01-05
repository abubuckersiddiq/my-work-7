package new_pakacage;

import java.util.Arrays;

public class p3 {
						//nth largest
	public static int[] solve(int a[])
	{
	    int count = 0;
	    for(int i = 0; i < a.length; i++)
	    {
	        for(int j = i + 1; j < a.length; j++)
	        {
	            if(a[i] == Integer.MIN_VALUE)
	            {
	                continue;
	            }
	            if(a[i] == a[j])
	            {
	                count++;
	                a[j] = Integer.MIN_VALUE;
	            }
	        }
	    }

	    int[] res = new int[a.length - count];
	    int idx = 0; // this tracks where to insert in res[]

	    for(int i = 0; i < a.length; i++)
	    {
	        if(a[i] != Integer.MIN_VALUE)
	        {
	            res[idx++] = a[i];
	        }
	    }

	    return res;
	}
	public static void main(String [] args)
	{
		int a[] = {8,3,4,8,7,6,4,1};
		int x[] = solve(a);
		System.out.println(Arrays.toString(x));
	}
}

	
	


