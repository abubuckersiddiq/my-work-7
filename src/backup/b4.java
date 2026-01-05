package backup;

public class b4 {
	
																//string frequency
																//i/p:
																	//hello world
	public static void frequency(String value)
	{
		char [] ch = value.toCharArray();
		int count = 1;
		for (int i = 0; i < ch.length; i++)
		{
			if (ch[i] == ' ')
			{
				continue;
			}
			count = 1;
			for (int j = i+1; j< ch.length; j++)
			{
				if (ch[i] == ch[j])
				{
					ch[j] = ' ';
					count++;
					
				}
				
			}
			System.out.println(ch[i] + "->" + count);
		}
		
 	}
	
	public static void main(String[] args) {
		String value  ="hello world";
		frequency(value);
	}

}
