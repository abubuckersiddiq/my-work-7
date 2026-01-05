package assignment;
import java.util.*;
public class ass5 {
														//	o/p = 	5 + 7 + 2 +3 = 17			
	public static boolean isPrime(int a)
	{
		if (a == 0 || a== 1)
		{
			return false;
		}
		
			
		for (int i = 2; i < a; i++)
		{
			if(a % i == 0)
			{
				return false;
			}
			
		}
		return true;
	}
	
	
	
	public static int addPrime(int a[]  )
	{
		int sum = 0;
		for (int i = 0; i <a.length ; i++)
		{
			if (isPrime(a[i]))
			{
				sum = sum + a[i];
				
			}
		}
		return sum;
	}
	
	public static void main (String [] args)
	{
		int a [] = {8,5,7,4,2,8,3};
		System.out.println(Arrays.toString(a));
		int res = addPrime(a);
		System.out.println("sum of the prime is :"+ res);
	}
	


}
