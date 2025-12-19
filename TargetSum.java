import java.util.*;

public class TargetSum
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
		
		System.out.print("Enter the Target Sum:");
		int el= sc.nextInt();
		int found=0;

		for(int i=0;i<n;i++)
		{
			for(int j=i+1;i<n;i++)
			{
				if(arr[i]+arr[j]==el)
				{
					System.out.println("Target Sum found at indices:"+i +","+j);
					found=1;
				}
			
			}
			if (found==0) 
			{
            		System.out.println("No such pair found.");
        		}
			
		}
	}
}