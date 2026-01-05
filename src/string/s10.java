package string;

public class s10 {
					//reverse the string execept spl character
	public static String reverse (String str)
	{
		char [] ch = str.toCharArray();
		int l = 0 , r = str.length()-1;
		while (l < r)
		{
			
			if (!Character.isLetter(ch[l]))
			{
				l++;
				
			}			else if (!Character.isLetter(ch[r]))
			{
				r--;
				
			}
			else {
			char  temp = ch[l];
			ch[l] = ch[r];
			ch[r] = temp;
			l++;
			r--;
			}
			
		}
		
		String res = new String(ch); 
		return res;
	}
	
	public static void main(String [] args)
	{
		String str = "hello# h-o-w ? a*r+e() you!";
		String res = reverse(str);
		System.out.println(res);
		
	}

}
