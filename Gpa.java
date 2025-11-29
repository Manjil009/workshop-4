import java.util.Scanner;

/**
 * Write a description of class Gpa here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Gpa
{public static void main(String [] args){
  System.out.println("Enter your GPA:");
  Scanner sc=new Scanner(System.in);
  double g=sc.nextDouble();
  if(g>0.0 && g<=4.0)
  {
      if(g<=4.00 && g>3.60)
      {
          System.out.println("Grade is A+");
      }
      else if(g<=3.60 && g>3.20)
      {
          System.out.println("Grade is A");
      }
      else if(g<=3.20 && g>2.80)
      {
          System.out.println("Grade is B+");
      }
      else if(g<=2.80 && g>2.40)
      {
          System.out.println("Grade is B");
      }
      else if(g<=2.40 && g>2.00)
      {
          System.out.println("Grade is C+");
      }
      else if(g<=2.00 && g>1.60)
      {
          System.out.println("Grade is C");
      }
      else if(g<=1.60 && g>0.80)
      {
          System.out.println("Grade is D");
      }
      else if(g<80 && g>0.00)
      {
          System.out.println("Grade is E");
      }
      else if(g==0){
          System.out.println("NG");
      }
  }
  else 
  {
      System.out.println("Invalid GPA entered");
  }
}
}