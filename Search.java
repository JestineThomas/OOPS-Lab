import java.util.*;

public class Search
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
		
		System.out.print("Enter the Element to Search:");
		int el= sc.nextInt();

		for(int i=0;i<n;i++)
		{
			if(arr[i]==el)
			{
				System.out.println("element Found at index:" +i);
				break;
			}
			else
			{
				System.out.println("Element not found at index:" +i);
			}
		}
	}
}