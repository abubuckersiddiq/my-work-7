package string;
import java.util.*;
public class s8 {
	static Scanner sidd = new Scanner(System.in);
	
																//	I/P : I 
															  //	      LOVE 
															  //	      GAMING
//																	O/P : 
//																		I 
//																		HATE 
//																		GAMING
	public static void change(String value ,String old , String morder)
	{
		String [] arr = value.split(" ");
		for (int i = 0; i < arr.length; i++)
		{
//			if (arr[i] == "love")  // ❌
			//cuz == check the memory add not the value itself

			if (arr[i].equals(old))
			{
				arr[i] = morder;
			}
			System.out.println(arr[i]);
		}
		
		
	}
	public static void main(String[] args) {
		System.out.print("enter a String:");
		String value = sidd.nextLine();
		
		System.out.print("enter a string you want to change:");
		String old = sidd.nextLine();
		System.out.print("replaced String:");
		String  morder = sidd.nextLine();
		change(value, old , morder);
		
		
		
		
	}
}
