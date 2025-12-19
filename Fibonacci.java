import java.util.*;
public class Fibonacci
{
	public static void fibo(int n)
	{
		int a=0,b=1;
		
		System.out.print("Fibonacci:" +a +"\t" +b);
		
		for(int i=2;i<n;i++)
		{
			int c=a+b;
			System.out.print("\t"+c);
			a=b;
			b=c;
		}
	}
			
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
	
		System.out.println("Enter the number of elements:");
		int n= sc.nextInt();
		fibo(n);
	}
}