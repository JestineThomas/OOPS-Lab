import java.util.*;
public class sine_cos
{
	public static double sine(double d)
	{
		return Math.sin(d);
	}
	public static double cosine(double d)
	{
		return Math.cos(d);
	}

	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
	
		System.out.println("Enter the degree:");
		double d=sc.nextDouble();
		double rad = d*((2*Math.PI)/360);
		System.out.println("Sin value:"+sine(rad));
		System.out.println("Cos value:"+cosine(rad));

	}
}