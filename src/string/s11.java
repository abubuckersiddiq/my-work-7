package string;

public class s11 {
//															 i/p :a3b12c0#2
//															 o/p : aaabbbbbbbbbbbb##
	public static String pattern (String str)
	{
		str = str + "";
		char cur = str.c harAt(0);
		String num = "" , res = "";
		for(int i =1; i< str.length(); i++)
		{
			char ch = str.charAt(i);
			if(Character.isDigit(ch))
			{
				num +=ch;
				
			}
			else
			{
				for (int j =1; j <= Integer.parseInt(num); j++ )
				{
					res += num;
				}
			}
\ 
		}
		return res;
	}
}
