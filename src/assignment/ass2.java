package assignment;

import java.util.Arrays;

public class ass2 {

	public static char [] lowertoupper (char [] a)
	{
		for(int i = 0; i<a.length; i++)
		{
			if(a[i] >= 'a' && a[i] <='z')
			{
				a[i] -= 32;
				
			}
			
			else if( a[i] >= 'A' && a[i] <='Z')
			{
				a[i] +=32;
				
			}
		}
		return a;
	}
	
	
	
	public static void main(String[] args)
	{
		char []a = {'A' , 'B' , 'd' , 'e' , 'z' , 'B'};
		char [] x = lowertoupper(a);
		System.out.println(Arrays.toString(a));
	}
}
