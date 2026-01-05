package string;

public class s3 {
	public static int vowels (String s1)
	{
		int count = 0;
		for (int i = 0; i<s1.length(); i++)
		{
			if(s1.charAt(i) == 'a' || s1.charAt(i) == 'e' || s1.charAt(i) == 'i' || s1.charAt(i) == 'o' || s1.charAt(i) == 'u' || s1.charAt(i) == 'A' || s1.charAt(i) == 'E' || s1.charAt(i) == 'I' || s1.charAt(i) == 'O' || s1.charAt(i) == 'U')
			{
				count++;
			}
		}
		return count;
	}
	
	
	public static void main(String [] args)
	{
		String s1 = "TATA BYE BYE";
		int x = vowels(s1);
		System.out.println("the total vowel is:"+ x);
	}

}
