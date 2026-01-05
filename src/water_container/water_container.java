package water_container;


//brute force
public class water_container {
	public static int container(int a[])
	{
		int max_capacity = 0;
		for(int i = 0; i<a.length-1 ; i++)
		{
			for(int j = i+1; j<a.length;j++)
//			{							length			breath
			{
				int capacity = Math.min(a[i], a[j]) * ( j - i);
				max_capacity = Math.max(max_capacity, capacity);
				
			}
			
			
		}
		return max_capacity;
	}
	
	public static void main(String[] args)
	{
		int a [] = {1,8,6,2,5,4,8,3,7};
		System.out.println("Maximum stored water:"+ container(a));
	}

}
