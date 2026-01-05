package subarray;

public class sum_of_subArray {
	public static int maxSubArray(int a[])
	{
		// OPTIMIZED METHOD IS KADANE APPORACH
		int  n = a.length , sum = 0 , max = Integer.MIN_VALUE ;
		for (int i = 0; i < n ; i++)
		{ 
			sum = 0;
			for (int j = i ; j < n ; j++)
			{
				sum += a[j];
				max = Math.max(max , sum);
				
			}

		}
		return max;
	}
	
	public static void main (String[] args)
	{
		int a[] = {-2,1,-3,4,-1,2,1,-5,4};
		int res = maxSubArray(a);
		System.out.println(res);
	}

}
