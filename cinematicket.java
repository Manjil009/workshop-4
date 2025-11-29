import java.util.Scanner;
public class cinematicket
{
    public static void main(String [] args){
    System.out.println("Enter movie language (E=English/N=Nepali/H=Hindi");
    double p=0,ppp=0,pp=0;
    Scanner sc=new Scanner(System.in);
    String lan=sc.next();
       if (lan.equals("N"))
       {
           System.out.println("Enter your age:");
           int age=sc.nextInt();
           if(age>=1 && age<=20)
           {
                p=150;
           }
           else if(age>20 && age<40)
           {
             p=250;
           }
           else if(age>=40)
           {
                p=200;
           }
           
       }
    else if(lan.equals("H"))
    {
        System.out.println("Enter your age:");
           int age=sc.nextInt();
           if(age>=1 && age<=20)
           {
                p=200;
           }
           else if(age>20 && age<40)
           {
             p=300;
           }
           else if(age>=40)
           {
                p=250;
           }

        
    }
    else if(lan.equals("E"))
    {
        System.out.println("Enter your age:");
           int age=sc.nextInt();
           if(age>=1 && age<=20)
           {
                p=250;
           }
           else if(age>20 && age<40)
           {
             p=350;
           }
           else if(age>=40)
           {
                p=300;
           }

    }
    else
    {
        System.out.println("The option are Hindi,English and Nepali. Please try again!!!!");
    }
    System.out.println("Are you a student?(Y/N)");
    String st=sc.next();
    if(st.equals("Y"))
    {
         pp =  p * 0.2;
    }
    else if(st.equals("N"))
    {
        pp=p;
    }
    System.out.println("Select date for movie:");
    System.out.println("Format=DD/Month Name in short form. (Eg:1/Jan)");
    String date=sc.next();
    switch(date)
    {
        case "25/Dec" : ppp=pp * 0.15; 
        case "1/Jan" :  ppp=pp * 0.15;
        case "22/Sept" :  ppp=pp * 0.15; 
        case "23/Sept" :  ppp=pp * 0.15; 
        case "24/Sept" :  ppp=pp * 0.15; 
        case "25/Sept" :  ppp=pp * 0.15;
        case "26/Sept" :  ppp=pp * 0.15; 
        case "27/Sept" :  ppp=pp * 0.15; 
        case "28/Sept" :  ppp=pp * 0.15;
        case "29/Sept" :  ppp=pp * 0.15; 
        case "30/Sept" :  ppp=pp * 0.15; 
        case "1/Oct" :  ppp=pp * 0.15; 
        case "19/Oct" :  ppp=pp * 0.15; 
        case "20/Oct" :  ppp=pp * 0.15;
        case "21/Oct" :  ppp=pp * 0.15; 
        case "22/Oct" :  ppp=pp * 0.15; 
        case "23/Oct" :  ppp=pp * 0.15;break;
            
    default: ppp=pp; break;
}
System.out.println("TOTAL=" +ppp+ ".THANK YOU!!!!!");
if(st.equals("Y"))
{
    System.out.println("---------20% off for Students---------");
}
}}