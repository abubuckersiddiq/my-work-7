package string;

//import java.util.Arrays;

public class s1 {
	public static String reverse( String a)
	{
		
		char [] ch = a.toCharArray();
		char res [] = new char [ch.length];
		int x = 0;
		for(int i = ch.length-1; i >= 0 ; i-- , x++)
		{
			res[x] = ch[i];
		}
		String res1 = new String(res);
		return res1;
	}
	
	
	public static void main(String [] args)
	{
		String a = new String("Siddiq");
		String  x = reverse(a);
		System.out.println(x);
	}
	

}
