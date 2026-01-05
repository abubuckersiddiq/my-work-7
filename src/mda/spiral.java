     package mda;

public class spiral {
	public static void main (String [] args)
	{
		int b [] [] = new int [5][5];
		int x = 1 , colst = 0 , colend = b[0].length-1 , rowst = 0, rowend = b.length-1; 
	
		
		for (int i = 0; i <= colend; i++ , x++)
		{
			b[rowst] [i]	= x;	
			//	12345	
		}
		rowst++;
		
		//rowst =1, colend= 4, colst = 0 , rowend = 4
		for (int i = rowst ; i <=rowend ; i++, x++)
		{
			b[i] [colend] = x;
			//6789
		}
		colend--;
		
		//rowst =1, colend= 3, colst = 0 , rowend = 4
		
		for (int i = colend ; i >=colst; i--, x++)
		{
			b[rowend] [i] = x;
		}
		rowend--;
		
		//rowst =1, colend= 3, colst = 0 , rowend = 3
		
		for (int i = rowend; i >=rowst; i--, x++)
		{
			b[i] [colst] = x;
		}
		colst++;
		
		//rowst =1, colend= 3, colst = 1 , rowend = 3
		
		for(int i =colst;i <= colend; i++, x++)
		{
			b[rowst] [i] = x;
		}
		rowst++;
		
		//rowst =2, colend= 3, colst = 1 , rowend = 3
		
		for (int i = rowst ;  i <= rowend; i++ , x++)
		{
			b[i][colend] = x; 
		} 
		colend--;
		
		//rowst =2, colend= 2, colst = 1 , rowend = 3
		for(int i = colend; i >=colst; i--, x++)
		{
			b[rowend] [i] = x;
		}
		rowend--;
		
		
		//rowst =2, colend= 2, colst = 1 , rowend = 2
		for(int i = rowst ; i <= rowend; i++, x++ )
		{
			b[i] [ colst] = x;
		}
		colst++;
		
		//rowst =2, colend= 2, colst = 2 , rowend = 2
		for(int i = colst; i <= colend; i++, x++)
		{
			b [ rowst] [i ] = x;
		}
		
		
		
		for(int i = 0; i < b.length; i++)
		{
			for(int j = 0; j < b[i].length; j++)       
			{
				System.out.print(b[i][j] + " ");
				
			}
			System.out.println();
		}
		
				
	}
}
