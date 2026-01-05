package assignment;

public class ass3 {
	
															//target sum using 2 pointer
	public static void target( int a[] , int target)
	{
		for(int i = 0; i < a.length; i++)
		{
			for ( int j = 0; j < a.length; j++)
			{
				if( a[i] + a[j] == target)
				{
					System.out.println(a[i] +"," + a[j]);
				}
			}
			
		}
	}
	
	public static void main(String [] args)
	{
		int a[] = { 2,1,8,4,3,6};
		int target1 = 10;
		target(a,target1);
		
	}

}
