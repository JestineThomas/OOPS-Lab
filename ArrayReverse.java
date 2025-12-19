import java.util.*;

public class ArrayReverse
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
		
		System.out.println("Array Reversed:");
		
		int i=0;
		int j=n-1;
		while(i<j)
		{
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
			j--;
		}
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		
	}
}