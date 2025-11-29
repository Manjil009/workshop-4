import java.util.Scanner;

/**
 * Write a description of class qtwo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qtwo
{
    public static void main(String[] args){
        System.out.println("Enter Number:");
        Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    if(num % 2==0)
    {
        System.out.println("The number is even");
    }
    else
    {
        System.out.println("The number is odd");
    }
    }
}