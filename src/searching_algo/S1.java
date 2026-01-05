package searching_algo;
public class S1 {
	
															//LINEAR SEARCHING
	public static int linearsearch(int [] a, int key)
	{
		int n = key;
		for (int i = 0; i <a.length ; i++)
		{
			if(n == a[i])
			{
				return a[i];
			}
		}
		return 0;
	}
	
	public static void main(String [] args)
	{
		int [] a = {1,2,3,4,5,6,7,8,9,10};
		int key = 20;
		int x = linearsearch(a,key);
		if(x== key)
		{
			System.out.println("key is found:"+ x);
			
		}
		else 
		{
			System.out.println("key is not  found: Invalid");
			
		}
	}
	
	
	
	
	
	

}
