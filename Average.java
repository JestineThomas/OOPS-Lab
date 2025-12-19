import java.util.*;
public class Average
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int a,b,c,sum;
		float avg;
		
		System.out.print("Enter the Three Numbers: ");
		
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		sum= a+b+c;

		avg = sum/3;
		System.out.print("Average of Three Numbers: "+avg);
	}
}		