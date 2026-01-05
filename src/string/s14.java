package string;
import java.util.*;
public class s14 {
//																			 I/P:ABCBACA
//																			 O/P : abc
	static Scanner sidd  = new Scanner(System.in);
	public static String repeat (String str)
	{
		String cur = "" , largest = "";
		str = str.toLowerCase();
		for(int i = 0; i<str.length(); i++)
		{
			char ch = str.charAt(i);
			if(cur.indexOf(ch) != -1)    
			{
				cur = cur.substring(cur.indexOf(ch)+1);
				
			}
			cur = cur + ch;
			if(cur.length() > largest.length())
			{
				largest = cur;
			}
		}
		return largest;
		
	}
	
	public static void main(String [] args)
	{
		System.out.print("enter your name:");
		String str = sidd.nextLine();
		String x  = repeat(str);
		System.out.println(x);
	}
																			

}
