public class Assignment_Operator
{
    public static void main(String[] args)
    {
        int a = 500;

        System.out.println("Addition = " + (a+=100));

        System.out.println("Subtraction = " + (a-= 250));

        System.out.println("Multiplication = " + (a*= 5));

        System.out.println("Division = " + (a/= 10));

        System.out.println("Modulus = " + (a%= 50));
    }
}