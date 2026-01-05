package assignment;

import java.util.Arrays;
																	//ADDING TWO ARRAYS TO ONE RES ARRAY AND THEN SORT IT  USING BUBBLE SORT 
public class ass6 {
	public static int[] add(int a[] , int b[])
	{
		int []res = new int [a.length + b.length];
		int x = 0  , x1 = a.length;
		for (int i = 0; i < a.length ; i++)
		{
			res [x] = a[i];
			x++;
		
		}
		x= 0;
		for (int i = res.length - a.length; i < res.length ; i++)
		{
			res [x1++] = b[x++];
		
		}
		return res; 
		
	}
	public static int [] bubble (int res[])
	{	
		//								[14, 16, 42, 36, 11, 18, 13, 24]
		//int a = 0, b = 0;
		for (int i = 0; i< res.length-1; i++)
		{
			///a = res[i];
			for(int j = 0; j<res.length-1; j++)
			{
				//b = res[j];
				if(res[j] > res[j+1])
				{
					int temp = res[j];
					res[j]= res[j+1];
					res[j+1] = temp;
					
				}
			}
			
		}
		return res;
	}
	
	
	
	
	public static void main(String[] args)
	{
		int a [] = {14,16,42,36};
		int b [] = {11,18,13,24	};
		int x [] = add(a, b);
		System.out.println("Input:" + Arrays.toString(x));
		int [] res1 = bubble(x);
		
		System.out.println("Output:"+ Arrays.toString(res1));
		
	}

}
