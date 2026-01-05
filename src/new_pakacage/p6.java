package new_pakacage;
														//BRUTE FORCE
public class p6 {
	public static void pair(int a[])
	{
		for (int i = 0; i < a.length -1 ; i++)
		{
			for (int j = 0; j <a.length ; j++)
			{
				
				if(a[i] == a[j])
				{
					continue;
				}
				System.out.print("("+a[i] + "," + a[j]+") \t");
				
				
			
			}
			System.out.println();
		}
	}
	
	
	public static void main(String [] args)
	{
		int [] a = { 8,3,4,5,2};
		pair(a);
	}

}
