
package searching_algo;
import java.util.*;
public class S2 {
	public static int binary(int a[] , int key)
	{
											//10,20,30,40,50
		int l = 0 , h = a.length-1;
		//0 <= 4
		while(l <= h)
		{
			int  m = (l + h )/ 2;
			if(key == a[m])
			{
				return a[m];
			}
			
			else if ( key < a[m])
				//20 < 30
			{
				
				h = m - 1;
				
			}
			
			else if(key > a[m])
				//20 > 30
			{
				l = m + 1;
				
			}
		}
		
		return 0;
		
	}
	
	
	
	public static void main(String [] args)
	{
		int a[] = {10,20,30,40,50};
		Arrays.sort(a);
		int key = 50;
		String res = (binary(a,key)== key) ? "present" : "invalid";
		System.out.println(res);
		
	}

}
