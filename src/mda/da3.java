package mda;

public class da3 {
	
												//spiral 
	public static void main(String [] args)
	{
		int a [] [] = new int [ 5] [5] ;
		int x = 1;
		for (int i = 0 ; i < a.length; i++)
		{
			for (int j = 0; j < a.length; j++)
			{
				a[i][j] = x++;
			}
		}
		
		
		
		for (int i = 0 ; i < a.length; i++)
		{
			for (int j = 0; j < a.length; j++)
			{
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
		
		
		int rowst = 0, rowend = a.length-1 , colst = 0 , colend = a[0].length-1;
		while (rowst <= rowend && colst <= colend)
		{
			
		}
	}
	
	

}
