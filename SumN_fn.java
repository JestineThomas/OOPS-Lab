import java.util.*;
public class SumN_fn
{
	public static int SumN(int n)
	{
		int sum=0;
		for(int i=0;i<=n;i++)
		{
			sum+=i;
		}
		return sum;
	}

	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value for n:");
		int n=sc.nextInt();
		int sum=SumN(n);
		System.out.println("SUM:"+sum);
	}
}
	