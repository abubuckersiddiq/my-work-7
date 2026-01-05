package backup;
import java.util.*;
public class b5 {
	public static  
	
	
	
	
	
	
													//rotation
	public static int [] rotation (int [] a, int n)
	{
		//i/p: 10,20,30,40,50
		int k = 0 , x = a.length-1;
		while (k < n  )
		{
			int first = a[0];
			for(int i = 1; i < a.length; i++)
			{
				a[i-1] = a[i];
				  
			}
			a[x] = first ;
			k++;
					
		}
		return a;
 
	}
	
	public static void main(String[] args) {
		int a[] = {10,20,30,40,50};
		int n = 88;
		int x[] = rotation(a,n);
		System.out.println(Arrays.toString(x));
		
	}
}
