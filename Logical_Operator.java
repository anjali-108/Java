public class Logical_Operator
{
	public static void main(String[] args)
	{
		int a=1000;
		int b=2000;

		System.out.println("Logical AND =" + (b>a && a<b));
		System.out.println("Logical OR =" + (a<b || b>a));
		System.out.println("Logical NOT =" + !(a>b));
	}
}
