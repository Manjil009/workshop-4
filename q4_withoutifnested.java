import java.util.Scanner;

/**
 * Write a description of class q4_withoutifnested here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4_withoutifnested
{
    public static void main(String [] args){
        System.out.println("Enter number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
    if(n%3==0 && n%5==0){
        System.out.println("The number is divisible by both 5 and 3");
    }
    else if(n%3==0)
    {
        System.out.println("The number is only divisible by 3");
    }
    else if(n%5==0){
        System.out.println("The n umber is only divisible by 3");
    }
        
    }
}