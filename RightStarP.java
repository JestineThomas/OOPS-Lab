import java.util.*;
public class RightStarP
{
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
		int c;
		c=1;
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print("*");
			}
			System.out.println("");
			c+=2;
		}
	}
}