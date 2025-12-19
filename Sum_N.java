import java.util.*;
public class Sum_N
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int i,n;
		int sum=0;

		System.out.print("Enter the total numbers: ");
		
		n = sc.nextInt();

		for(i=0;i<=n;i++)
		{
			sum=sum+i;
		}

		System.out.print("Sum of  Numbers: "+sum);
	}
}