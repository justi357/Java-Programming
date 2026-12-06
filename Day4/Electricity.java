package Day4;
import java.util.Scanner;
public class Electricity{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter how much electricity used:");
        double e = sc.nextDouble();
        double bill = 0;
        if (e<=100){
            bill=0;
            System.out.print("Free");
        }
        else if (e>=101 && e<=300){
            bill= (e-100)*5;
            System.out.print(bill);
        }
        else if(e>300){
            bill= (200*5) + (e-300)*10;
            System.out.print(bill);
        }
        else if(e>500){
            bill=e*0.2;
            System.out.print(bill);
        }
    }
}
