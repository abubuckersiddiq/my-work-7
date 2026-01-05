package new_pakacage;

public class p1 {
	public static int sunlight(int a[])
	{
		int count = 0, largest_building = 0;
		for(int i = 0; i<a.length; i++)
		{
			
			if(largest_building < a[i] )
			{
				count++;
			}
			largest_building = Math.max(largest_building, a[i]);
		}
		return count;
		
	 }
	
	public static void main(String [] args) 
	{
		int a [] = {5,6,3,2,8,10,4};
		System.out.println("total building which recieves the sunlight:"+ sunlight(a));
	}
}
