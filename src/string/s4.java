package string;

public class s4 {
	public static boolean panagram (String s1)
	{
		s1 = s1.toLowerCase();
		boolean occurance [] = new boolean [26] ;
		for (int i = 0; i <s1.length() ; i++)
		{
			char ch = s1.charAt(i);
			if(ch >= 'a' && ch <= 'z')
			{
				occurance[ch - 97] = true;
						//      a = 97
				//it is not possible when 
				//occurance[i] = true;
				//if the value repeats in string in eg: "hello" then it will get array index out of bond exeception 
				
				
				
			}
		}
		
		
		for (int i = 0; i < occurance.length; i++)
		{
			if(!occurance[i])
			{
				return false;
			}
				
		}
		
		
		return true;
	}
	
	
	public static void main(String [] args)
	{
		String s1 = "The quick brown foxf jumps over the lazy dog";

		boolean x  = panagram(s1);
		System.out.println((x)? "panagraam" : "not a panagram");
		
	}
}
