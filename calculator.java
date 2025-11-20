import java.util.Scanner;

/**
 * Write a description of class calculato here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the first Number=");
    int first_num = sc.nextInt();
    
    System.out.println("Enter the operation=");
    sc.nextLine();
    String operation = sc.nextLine();
    
    System.out.println("Enter the second Number=");
    int second_num = sc.nextInt();
    
    int result = (operation == "+")?first_num+second_num:(operation == "-")?first_num-second_num:(operation=="*")?first_num*second_num:(operation == "/")?first_num/second_num: 0;
    
    System.out.println(result);
    
    }
    
}