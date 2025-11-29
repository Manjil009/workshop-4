import java.util.Scanner;

public class government{
    public static void main(String [] args){
        System.out.println("Enter your annual income:");
        Scanner sc= new Scanner(System.in);
        float income=sc.nextFloat();
        if(income>=00000.00 && income<=500000.00)
        {
            System.out.println("Your Tax Rate is 1%");
            double tax=0.01* income;
            System.out.println("You need to pay:" +tax+ " as tax in:" +income);
        }
        if(income>=500001 && income<=7000000)
        {
            System.out.println("Your Tax Rate is 10% + Rs.5,000");
            double tax=0.1 * income+5000;
           System.out.println("You need to pay:" +tax+ " as tax in:" +income);
        }
        if(income>=700001 && income<=1000000)
        {
            System.out.println("Your Tax Rate is 20% + Rs.15,000");
            double tax=0.2 * income+15000;
           System.out.println("You need to pay:" +tax+ " as tax in:" +income);
        }
        if(income>=10000001 && income<=2000000)
        {
            System.out.println("Your Tax Rate is 30% + Rs.35,000");
            double tax=0.3 * income+35000;
           System.out.println("You need to pay:" +tax+ " as tax in:" +income);
        }
        if(income>=2000001 && income<=5000000)
        {
            System.out.println("Your Tax Rate is 36% + Rs.3,35,000");
            double tax=0.36 * income+335000;
           System.out.println("You need to pay" +tax+ " as tax in " +income);
        }
        if(income>=5000001 )
        {
            System.out.println("Your Tax Rate is 39% + Rs.11,35,000");
            double tax=0.39 * income+1135000;
           System.out.println("You need to pay" +tax+ " as tax in " +income);
        }
        
    }
}