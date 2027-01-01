import java.util.Scanner;
public class Billing_System
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("------ GROCERY SHOP BILLING SYSTEM ------");
	
		String Name;
		int Quantity;
		double Rate , Total_Amount , Discount=0 ,Final_Amount;

		System.out.println("Enter Product Name :");
		Name=sc.nextLine();

		System.out.println("Enter Product Quantity :");
		Quantity=sc.nextInt();

		System.out.println("Enter Product Rate :");
		Rate=sc.nextDouble();

		Total_Amount = Rate * Quantity;

		if(Total_Amount >= 2000)
		{
			Discount=Total_Amount * 0.10;
		}
		
		Final_Amount=Total_Amount - Discount;
		
		System.out.println("----- Final Bill -----");
		System.out.println("Product Name : " + Name);
        	System.out.println("Quantity     : " + Quantity);
        	System.out.println("Rate         : Rs." + Rate);
		System.out.println("Total_Amount : Rs." + Total_Amount);
		System.out.println("Discount     : Rs." + Discount);
		System.out.println("Final_Amount : Rs." + Final_Amount);

		System.out.println("Thank You For Shopping. ");

		sc.close();
	}
}