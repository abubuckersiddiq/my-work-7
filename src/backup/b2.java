package backup;

public class b2 {
	//replace with using inbuild function
	public static String replace (String value)
	{
		String s1 = value.replace("love", "hate");
		return s1;
	}
	
	public static void main(String[] args) {
		String value = "i love biriyani";
		String x = replace(value);
		System.out.println(x);
		
	}
}
