package string;

public class s5 {
																	//ADD THE NUMBERS IF THEY ARE NUMBERS IN THE STRING
																				//	if its minus subtract it program in s9 on same pacakge
																				//I/P: SIDD351IQ  
																				// 0/P : sum: 10
	
	public static int sum(String str)
	{
		int sum = 0;
		for(int i = 0; i<str.length(); i++)
		{
			char ch = str.charAt(i);
			if(ch >= '1' && ch <= '9' )
			{
				ch -= 48;
				sum += ch;
				
				
			}
		}
		return sum;
	}
	
	public static void main(String[] args) {
		String str = "SIDD451IQ ";
		int x = sum(str);
		System.out.println("sum:" + x);
	}

}
