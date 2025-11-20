import java.util.Scanner;

public class Input{
    
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the first numbe=");
        int firstNumber =sc.nextInt();
        System.out.println("Enter the second number=");
        int secondNumber = sc.nextInt();
        int result = firstNumber+secondNumber;
        System.out.println(firstNumber+"+"+secondNumber+"="+result);
        System.out.println("Sum of two number is"+result);
    
    }
}

