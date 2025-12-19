import java.util.*;
public class Hcf
{
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
		
		int a,b;
		
		System.out.println("Enter two numbers to find HCF: ");
		a=sc.nextInt();
		b=sc.nextInt();
		
		while(b!=0)
		{
			int temp=b;
			b=a%b;
			a=temp;
		}
		
		System.out.println("HCF:"+a);
	}
}

			