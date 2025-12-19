import java.util.*;
public class ReverseN
{
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);

		int n;
		System.out.println("Enter the Number to Reverse:");
		n = sc.nextInt();
		
		int temp;
		int rev=0;	
		while(n!=0)
		{
			temp=n%10;
			rev = rev*10+temp;
			n=n/10;
		}
		System.out.println("Reversed :" +rev);
	}
}
		

		
