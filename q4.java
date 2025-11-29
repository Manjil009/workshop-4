import java.util.Scanner;

/**
 * Write a description of class q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{
    public static void main(String[] args){
        System.out.println("Enter the number:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%3==0)
        {
            if(n%5==0){
                System.out.println("The number is divisible by 3 and 5");
            }
            else
            {
                System.out.println("The number is only divisible by 3");
            }
        }
        else if(n%5==0)
        {
           System.out.println("The number is only divisible by 5"); 
        }
        else
        {
            System.out.println("The number isnt divisible by 3 nor 5");}}}