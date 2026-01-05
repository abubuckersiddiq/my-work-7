package subarray;

public class kadane {
	public static int kadane(int a[])
	{
		int sum = 0 , max = Integer.MIN_VALUE , n = a.length;
		for(int i = 0; i < n ; i++)
		{
			sum = sum + a[i];
			max = Math.max(max, sum);
			sum = (sum < 0) ? 0 :sum ;
			
		}
		return  max;
		
		
	}
	
	public static void main(String [] args)
	{
		int a[] = 	{-2,1,-3,4,-1,2,1,-5,4};
		int x = kadane(a);
		System.out.println(x);
				
	}

}
