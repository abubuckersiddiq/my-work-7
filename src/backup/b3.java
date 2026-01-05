package backup;

public class b3 {
	public static String  subs(String value)
	{
//		value = "java include substring"
//				 0123456789
		String str = value.substring(0, 4);
						  // substring(st, end-1)
									 
		return str;
		
		
	}
	public static void main(String[] args) {
		String value = "java include substring";
		String x = subs(value);
		System.out.println(x);
	}

}
