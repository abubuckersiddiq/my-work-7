package string;
import java.util.*;
public class s6 {
																				//REMOVE DUPLICATES FROM THE STRING 	
	static Scanner sidd = new Scanner(System.in);
	public static String remove_dup(String name)
	{
		String res = "";
		for (int i  = 0; i < name.length(); i++)
		{
			char ch = name.charAt(i);
			String new1 = String.valueOf(ch);
			if(!res.contains(new1))
			{
				res += new1;
			}
		}
		return res;
			 
	}
	 
	public static void main(String [] args)
	{
		System.out.print("enter a String which you need to remove duplicates:");
		String name = sidd.nextLine();
		System.out.println(name);
		String res = remove_dup(name);
		System.out.println("result :"+ res);
		
	}
}





















































































