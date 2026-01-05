package mda;
import java.util.*;
public class da2 {
	static Scanner sidd =  new Scanner(System.in);
	public static void main(String[] args)
	{
											//					dynamic MDA
		System.out.println("\t\t\tenter which size  you want your matrix should look like");
		System.out.print("enter row size:");
		int row =sidd.nextInt();
		System.out.print("enter col size:");
		int col =sidd.nextInt();
		int [][] a = new int [row] [col];
		for(int i = 0; i < a.length; i++)
		{
			for (int j = 0; j < a.length; j++)
			{
				System.out.print("enter a value:");
				a[i][j] = sidd.nextInt();
				
			}
		}
		
		
		System.out.println("\t\t\t Your Matrix is :");
		for(int i = 0; i < a.length; i++)
		{
			for (int j = 0; j < a.length; j++)
			{
				System.out.print(a[i][j] + " "); 
				
				
			}
			System.out.println();
		}
	}
}
