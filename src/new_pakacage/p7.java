package new_pakacage;

public class p7 {
	
	public static void frequency (int a [])
	{
										//int a[] = { 1,0,5,0,1,2,5,1};
		int x = 0 , count = 0;
		for(int i = 0; i < a.length; i++)
		{
			if(a[i] == Integer.MIN_VALUE)
			{
				continue;
			}
			x = a[i];
			count = 0;
			for (int j = 0; j<a.length;j++)
			{
				
				if (x == a[j])
				{
					count++;
					a[j] = Integer.MIN_VALUE;
				}
				
				
			}
			System.out.println(x + "->" + count);
		}

	}
	
	
	
	public static void main(String [] args)
	{
		int a[] = { 1,0,5,0,1,2,5,1};
		frequency(a);
				
	}

}
