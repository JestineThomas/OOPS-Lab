import java.util.*;

public class ArrayEx
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int sum=0;
		
		System.out.println("Enter number of elements:");
		int n = sc.nextInt();
		
		int arr[]= new int[n];
		
		System.out.println("Enter the array Elements");
		
		for(int i=0;i<n;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Array:");
		
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		
		for(int i=0;i<n;i++)
		{
			sum +=arr[i];
		}
		System.out.print("Sum of Elements :"+sum);
	}
}