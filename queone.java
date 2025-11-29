
import java.util.Scanner;

/**
 * Write a description of class queone here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class queone
{
    public static void main(String[] args){
        System.out.println("Enter students marks");
        Scanner sc=new Scanner(System.in);
        float m=sc.nextFloat();
        if (m<20.00)
        {
            System.out.println("FAIL");
        }
        else
        {
            System.out.println("PASS");
        }
        
    }
}