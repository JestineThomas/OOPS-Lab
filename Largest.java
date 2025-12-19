import java.util.*;
public class Largest
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int a,b,c,largest;
		
		System.out.print("Enter the Three Numbers: ");
		
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		largest=a;
		
		if(largest<=b)
		{
			largest=b;
		}
		else if(largest<=c)
		{
			largest=c;
		}
		else
		{
			largest = a;
		}
		
		System.out.print("Largest : "+largest);
	}
}		