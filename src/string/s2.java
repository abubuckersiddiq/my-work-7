package string;

public class s2 {
	public static String solve (String a)
	{
		
		char [ ]ch = a.toCharArray();
		char [] ch1 = new char [ch.length];
		for(int i = 0; i < ch.length; i++)
		{
			if(ch[i] >= 'a' && ch[i] <= 'z')
			{
				ch1[i] = (char) (ch[i] - 32);
			}
			else if (ch[i] >= 'A' && ch[i] <= 'Z')
			{
				ch1[i] = (char) (ch[i] + 32);
			}
			
			else {
				ch1[i] = ch[i];
			}
		}
		
		String s1 = new String(ch1);
		
		return s1;
	}
	
	public static void main(String [] args)
	{
		String s1 = "Pr#aN7Va";
		String s2 = solve(s1);
		System.out.println(s2);
	}
	

}
