package subarray;

public class print_subarray {
	public static void subArray(int a[])
	{	
					 //   I/P : 2,6,8,10
						//O/P:	2 2 6 2 6 8 2 6 8 10 
	//							6 6 8 6 8 10 
//								8 8 10 
//								10 
		
		int sum = 0;
		for(int i = 0; i <a.length ; i++)
		{
			for(int j = i ; j <a.length ; j++)
			{
				//sum = 0;
				for(int k = i ; k<= j ; k++)
				{
					//sum = sum + a[k];
					//System.out.print(sum + " ");
					System.out.print(a[k] +" ");
					
				}
				//System.out.print(" , ");
				
			}
			System.out.println();
		}
	}
	
	public static void main(String [] args)
	{
		int a[] = {2,6,8,10};
		subArray(a);
	}

}
