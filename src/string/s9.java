package string;

public class s9 {
	public static int sum(String str)
	{ 
																//I/P:S2357DD-10IQ
		int sum = 0 , sub = 0;
		for(int i = 0; i<str.length(); i++)
		{
			char ch = str.charAt(i);
			if(ch >= '1' && ch <= '9' )
			{
				ch -= 48;
				sum += ch;
				
				
			}
			
			if(ch == '-')
			{
				for(int j = ch+1; j <str.length(); j++ )
				{
					if(j >= '1' && j <= '9')
					{
						
					}
				}

			}
		}
		return sum;
	}

}
