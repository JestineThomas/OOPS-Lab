import java.util.*; //scanner is inside the directory "util"(we can use util.scanner too)

public class Sum
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in); //a class to take input from user(sc is just variable name)
		int a;
		int b;
		int sum;

		System.out.print("Enter two Numbers: ");
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		sum = a+b;
		System.out.print("Sum of Two numbers: "+sum);
	}
}