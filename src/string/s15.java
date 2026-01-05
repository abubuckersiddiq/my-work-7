package string;

public class s15 {
	public static int getcount(String str )
	{
		int count = 0 , temp = Integer.parseInt(str);
		while(temp > 0)
		{
			count++;
			temp /=10;
			
		}
		return count;
	}
	
	
	
	
	public static void  rotate (int count ,String str)
	{
		char [] ch = str.toCharArray();
		while (count > 0)
		{      
			char first = ch[0];
			for (int i = 1; i<ch.length; i++)
			{
				ch[i-1] = ch[i];
			}
			ch[ch.length-1] =first;
			
			String value = new String(ch);
			int temp = Integer.parseInt(value);
			if(isprime(temp))
			{
				System.out.println(value +" : it is prime");
			}
			else
			{
				System.out.println(value + " : it is not");
			}
			
			count--;
			
		}
	}
	
	public static boolean isprime(int temp)
	{
		if (temp == 1)
		{
			return false;
		}
		if (temp == 2)
		{      
			return true;
		}
		if (temp % 2 == 0)
			return false;
		for(int i = 3; i*i <= temp ; i+=2 )
		{
			if(temp % i == 0)
			{
				return false;
			}
		}
		return true;

	}
	
	
	public static void main(String[] args) {
		String str = "1193";
		int getcount = getcount(str);
		rotate(getcount , str);
		
	}

}
