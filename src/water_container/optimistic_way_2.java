package water_container;

public class optimistic_way_2 {
	public static int optimistic (int a [])
	{
		int cp = a[0], max_profit = 0;
		for (int i = 1; i<a.length; i++)
		{
			int sp = a[i];
			int profit = sp - cp;
			max_profit = Math.max(max_profit, profit);
			cp = (profit < 0) ? sp:cp;
			
		}
		return max_profit;
	
	}
	
	
	public static void main(String args[])
	{
		int[] a = {10, 8, 6, 4, 9, 1};
		System.out.println("max_profit"+ optimistic(a)); 
	}
}
 