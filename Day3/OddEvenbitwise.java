package Day3;
import java.util.Scanner;
public class OddEvenbitwise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        if((num & 1) == 0){
            System.out.print("Even");
        }
        else{
            System.out.print("Odd");
        }
        sc.close();
    }
}
