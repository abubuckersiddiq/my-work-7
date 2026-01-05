package new_pakacage;

public class p5 {
	
													//program to return array whether it is sorted or unsorted 
																//IF IT IS SORTED WHETHER IT IS ASCENDING OR DESCENDING
	public static boolean issorted(int a[])
	{
		for(int i = 0; i < a.length-1;i++)
		{
			if(a[i]> a[i+1])
				//1,2,2,3,4,5,
			{
				return false;
			}
		}
		return true;
		
	}
	public static boolean descending(boolean x,int a[])
	{
		
		
		if (!x)
		{
			for(int i = 0; i<a.length-1; i++)
			{
				if(a[i] < a[i+1])
							//5,4,3,2,1
				{
					return false;
					
				}
			}
			return true;	
		}
		else
		{
			return false;
		}
	
	}
	
	
	
	
	
	
	
	public static void main(String [] args)
	{
		int a [] = {5,4,3,2,1};
		boolean x = issorted(a);
		boolean x1  = descending(x,a);
		if(x)
		{
			System.out.println("It is Sorted in asscending order");
		}
		else if (x1)
		{
			System.out.println("It is sorted in Descending order");
		}
		
		else {
			System.out.println("unsorted");
		}
	}
	
}
