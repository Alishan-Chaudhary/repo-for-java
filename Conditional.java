import java.util.Scanner;

public class Conditional{
    
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the first numbe=");
        int firstNumber =sc.nextInt();
        System.out.println("Enter the second number=");
        int secondNumber = sc.nextInt();
        int bigger =(firstNumber>secondNumber)?firstNumber:secondNumber;
        System.out.println("bigger number is "+bigger);
    
    }
}