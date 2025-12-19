import java.util.*;

public class PeakArr
{
	public static int peak(int arr[])
	{
		int peak=-1;
		for(int i=0;i<n;i++)
		{
			if(i==0)
				if(arr[0]>arr[1])
					return 0;
			
			if(arr[i]<(arr[i+1])&& arr[i+1])


	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of elements:");
		int n = sc.nextInt();
		
		int arr[]= new int[n];
		
		System.out.println("Enter the array Elements");
		
		for(int i=0;i<n;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Array:");
		