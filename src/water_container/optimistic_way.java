package water_container;

public class optimistic_way {
	public static int stock(int a[])
	{
		int max_profit = 0;
		int cp = 0;
		int sp = a.length-1;
		while(cp < sp)
		{
//							4   -   7
			int profit = a[sp] - a[cp];
			max_profit = Math.max(max_profit, profit);
			
			if(a[cp] > a[sp])
			{
				sp--;
			}
			
			else if(a[cp] < a[sp]) 
			{
				cp++;
			}
			
			else {
				cp++;
				sp--;
			}
			
			
		}
		return max_profit;
	}
	
	public static void main(String [] args) 
	{
		int[] a = {10, 8, 6, 4, 2, 9};
		//                                                                                         needed to ask him 


		System.out.println("Max profit:"+ stock(a));
	}
	

	
}
