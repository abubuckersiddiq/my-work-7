package string;

import java.util.*;

public class s7 {
	static Scanner sidd = new Scanner(System.in);
																	//SPLIT FUCNTION 
//																		I/P: I LOVE GAMING
//																		0/P : I 
//																		      LOVE 
//																		      GAMING
	public static void split(String value)
	{
		String [] arr = value.split(" ");
		 for (int i = 0; i < arr.length; i++)
		 {
			 System.out.println(arr[i]);
		 }	
	}
	public static void main(String[] args) {
		System.out.print("enter a String:");
		String value = sidd.nextLine();
		split(value);
		
		
	}
}
