package water_container;

public class stockprice {
	public static int stock(int a[])
	{
		int max_profit = 0;
		for(int i = 0; i<a.length-1;i++)
		{
			int cp = a[i];
			for(int j = i + 1 ; j < a.length ; j++)
			{
				int sp = a[j];
				int profit = sp - cp;
				max_profit = Math.max(max_profit, profit);
				
				
			}
			
		}
		return max_profit;

	}
	
	
	public static void main(String [] args)
	{
		int[] a = {10, 8, 6, 4, 2, 9};
		System.out.println("Max profit:"+ stock(a));
	}


}
