package assignment;

public class ass7 {
	public static boolean isprime(long n)
	{
		if (n==0 || n ==1)
		{
			return false;
		}
		else if (n ==2)
		{
			return true;
		}
		else {
			for(int i = 2; i < n ; i++)
			{
				if(n  % i == 0)
				{
					return false;
				}
			}
			return true;
		}
	}
	
	public static void main(String [] args)
	{
		long n = 11937896;
		boolean x = isprime(n);
		System.out.println(x);
	}
}
