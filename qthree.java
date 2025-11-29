import java.util.Scanner;

/**
 * Write a description of class qthree here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qthree
{
    public static void main(String [] args){
        System.out.println("Enter a number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if (n>0)
        {
            System.out.println("Positive");
        }
        else if(n<0)
        {
            System.out.println("Negative");
        }
        else
        {
            System.out.println("Zero");
        }
    }
}