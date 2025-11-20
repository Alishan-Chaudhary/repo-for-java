package week3;


/**
 * Write a description of class DataTypeExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeExample
{
    public static void main(String[]arg)
    {
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.BYTES);
        System.out.println(Float.SIZE);
        
        byte b =12;
        byte c =13;
        byte d=(byte)(b+c);
        float f = 2.55f;
        
        int a = 10;
        float g = 2.33f;
        double k = 2.44;
        
        int x = a+(int)(g+k);
        System.out.println(x);
        
        int y = 10;
        int u = 4;
        
        float result = (float)y/u;
        System.out.println(result);
        
        
        System.out.println("my name is");
        System.out.println("Alishan");
        
        System.out.println("my name is \n alishan");
        
        int length = 10;
        int breath = 20;
        
        float area = length*breath;
        float perimeter = 2*((float)length+breath);
        System.out.println("Area of rectangel is ="+area);
        System.out.println("Perimeter of rectange is ="+perimeter);
        
        int principal = 500;
        int year = 5;
        float rate= 2.3f;
        
        float SI= (principal*year*rate)/100;
        System.out.println(SI);
        
        
    }
}